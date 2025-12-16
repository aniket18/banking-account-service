package com.banking.account_service.services;

import com.banking.account_service.dto.*;
import com.banking.account_service.entity.Account;
import com.banking.account_service.entity.AccountAudit;
import com.banking.account_service.entity.AccountTypeConfig;
import com.banking.account_service.entity.Branch;
import com.banking.account_service.exception.*;
import com.banking.account_service.feign_clients.CustomerClient;
import com.banking.account_service.repositories.AccountAuditRepository;
import com.banking.account_service.repositories.AccountRepository;
import com.banking.account_service.repositories.AccountTypeConfigRepository;
import com.banking.account_service.repositories.BranchRepository;
import feign.FeignException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final AccountRepository accountRepository;
    private final AccountAuditRepository accountAuditRepository;
    private final AccountTypeConfigRepository accountTypeConfigRepository;
    private final BranchRepository branchRepository;
    private final HttpServletRequest httpServletRequest;
    private final CustomerClient customerClient;

    @Transactional
    public AccountResponse createAccount(Integer customerId, AccountCreateRequest request){
        log.info("Creating account for customer: {}",customerId);

        //Validate customer exists via onboarding service
        CustomerProfileResponse customer;

        try{
           customer = customerClient.getCustomerProfile(customerId);
        } catch (FeignException.NotFound ex){
            throw new CustomerNotFoundException("Customer with ID "+customerId+" not found");
        }

        if(!customer.isActive()){
            throw new InvalidAccountOperationException("Cannot create account for inactive customer");
        }

        //Validate branch exists
       Branch branch = branchRepository.findByBranchCode(request.getBranchCode())
                .orElseThrow(() -> new BranchNotFoundException("Branch with code "+request.getBranchCode()+" not found"));

       //Check if customer already has this account type
        if(accountRepository.existsByCustomerIdAndAccountType(customerId,request.getAccountType())){
            throw new DuplicateAccountException(
                    "Customer already has a "+request.getAccountType()+" account");
        }

        //Get AccountType Configuration
       AccountTypeConfig config  =
               accountTypeConfigRepository.findByAccountType(request.getAccountType())
                       .orElseThrow(() -> new InvalidAccountTypeException("Invalid Account Type: "+request.getAccountType()));

        //Validate initial balance meets minimum requirement
        if(request.getInitialBalance().compareTo(config.getMinimumBalance()) < 0){
            throw new InsufficientBalanceException("Initial balance must be at least"+config.getMinimumBalance());
        }

        //Create Account
        Account account = new Account();
        account.setAccountNumber(generateAccountNumber());
        account.setCustomerId(customerId);
        account.setAccountType(request.getAccountType());
        account.setBalance(request.getInitialBalance());
        account.setCurrency(request.getCurrency());
        account.setBranch(branch.getBranchName());
        account.setIfscCode(branch.getIfscCode());
        account.setAccountStatus("ACTIVE");
        account.setInterestRate(config.getInterestRate());
        account.setMinimumBalance(config.getMinimumBalance());
        account.setOverdraftLimit(config.getOverdraftAllowed() ? BigDecimal.valueOf(10000) : BigDecimal.ZERO);

        Account savedAccount = accountRepository.save(account);

        //Create audit logs
        createAuditLog(savedAccount.getAccountId(),"CREATE",null,null,
                "Account Created",customerId);

        log.info("Account created successfully : {}", savedAccount.getAccountNumber());

        return mapToResponse(savedAccount);
    }


    @Transactional
    public AccountResponse updateAccount(Integer customerId, AccountUpdateRequest request){
        log.info("Updating account: {} for customer: {}" , request.getAccountId(),customerId);

        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with ID "+request.getAccountId()+" not found"
                ));

        //Verify account belongs to customer
        if(!account.getCustomerId().equals(customerId)){
            throw new UnAuthorizedAccountAccessException(
                    "Account does not belong to customer"
            );
        }

        //Update fields
        if(request.getAccountStatus() != null && !request.getAccountStatus().equals(account.getAccountStatus())){
            createAuditLog(request.getAccountId(), "STATUS_CHANGE", "accountStatus",
                    account.getAccountStatus(), request.getAccountStatus(), customerId);
            account.setAccountStatus(request.getAccountStatus());
        }

        if(request.getBranchCode() != null){
          Branch branch = branchRepository.findByBranchCode(request.getBranchCode())
                  .orElseThrow(() -> new BranchNotFoundException("Branch with code "+request.getBranchCode()+" not found"));

          if(!branch.getBranchCode().equals(request.getBranchCode())){
              createAuditLog(request.getAccountId(), "BRANCH_CHANGE", "branch", account.getBranch(), branch.getBranchName(),
                      customerId);

              account.setBranch(branch.getBranchName());
          }
        }

        if(request.getIfscCode() != null){
            createAuditLog(account.getAccountId(), "UPDATE", "ifscCode", account.getIfscCode(),
                    request.getIfscCode(), customerId);
            account.setIfscCode(request.getIfscCode());
        }

        if(request.getOverdraftLimit() != null){
            createAuditLog(account.getAccountId(), "UPDATE", "overDraftLimit", account.getOverdraftLimit().toString(),
                    request.getOverdraftLimit().toString(), customerId);
            account.setOverdraftLimit(request.getOverdraftLimit());
        }

        Account updateAccount = accountRepository.save(account);
        log.info("Account updated successfully: {}", updateAccount.getAccountNumber());

        return mapToResponse(updateAccount);
    }

    //Delete account
    @Transactional
    public void deleteAccount(Integer customerId, Integer accountId){
        log.info("Deleting account: {} for customer: {}", accountId,customerId);

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with ID "+accountId+" not found"
                ));

        //Verify account belongs to customer
        if(!account.getCustomerId().equals(customerId)){
            throw new UnAuthorizedAccountAccessException(
                    "Account does not belong to customer"
            );
        }

        //Check if account balance is zero
        if(account.getBalance().compareTo(BigDecimal.ZERO) > 0){
            throw new InvalidAccountOperationException(
                    "Account cannot be deleted. Balance is not zero."
            );
        }

        //Soft Delete - Mark as CLOSED
        account.setAccountStatus("CLOSED");
        accountRepository.save(account);

        createAuditLog(account.getAccountId(), "DELETE", null, null,
                "Account Closed", customerId);

        log.info("Account deleted/closed successfully: {}", account.getAccountNumber());
    }

    @Transactional(readOnly = true)
    public AccountResponse getAccountById(Integer customerId, Integer accountId){
        log.info("Fetching account: {} for customer: {}", accountId,customerId);

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account not found: "+accountId
                ));

        //Verify account belongs to customer
        if(!account.getCustomerId().equals(customerId)){
            throw new UnAuthorizedAccountAccessException(
                    "Account does not belong to customer"
            );
        }

        return mapToResponse(account);
    }

    //Get All Accounts By Customer

    @Transactional(readOnly = true)
    public List<AccountResponse> getAllAccountsByCustomer(Integer customerId){
        log.info("Fetching all accounts for customer: {}", customerId);

       List<Account> accounts = accountRepository.findByCustomerId(customerId);

       return accounts.stream()
               .map(this::mapToResponse)
               .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getAllAccounts(){
        log.info("Fetching all accounts in the system");

        List<Account> accounts = accountRepository.findAll();

        return accounts.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    //Update Account status
    @Transactional
    public AccountResponse updateAccountStatus(Integer customerId, AccountStatusChangeRequest request){
        log.info("Changing status of account {} to {}", request.getAccountId(),request.getAccountStatus());

        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException (
                        "Account with ID "+request.getAccountId()+" not found"
                ));
        //Verify account belongs to customer
        if(!account.getCustomerId().equals(customerId)){
            throw new UnAuthorizedAccountAccessException(
                    "Account does not belong to customer"
            );
        }
        String oldStatus = account.getAccountStatus();
        account.setAccountStatus(request.getAccountStatus());

        Account updatedAccount = accountRepository.save(account);

        createAuditLog(request.getAccountId(), "STATUS_CHANGE", "accountStatus", account.getAccountStatus()
        , request.getAccountStatus(), customerId);

        return mapToResponse(updatedAccount);
    }

    //Update Account Balance
    @Transactional
    public AccountResponse updateBalance(Integer customerId, AccountBalanceUpdateRequest request){
        log.info("Updating the balance of account: {} for customer: {}", request.getAccountId(), customerId);

        Account account = accountRepository.findById(request.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(
                        "Account with ID "+request.getAccountId()+" not found"
                ));

        //Verify account belongs to customer
        if(!account.getCustomerId().equals(customerId)){
            throw new UnAuthorizedAccountAccessException(
                    "Account does not belong to customer"
            );
        }

        BigDecimal oldBalance = account.getBalance();
        BigDecimal newBalance;

        if("CREDIT".equals(request.getTransactionType())){
            newBalance = oldBalance.add(request.getAmount());
        } else if ("DEBIT".equals(request.getTransactionType())) {
            newBalance = oldBalance.subtract(request.getAmount());

            if(newBalance.compareTo(BigDecimal.ZERO) < 0){
                throw new InsufficientBalanceException(
                        "Insufficient balance for debit transaction"
                );
            }
        }else{
            throw new InvalidAccountOperationException(
                    "Invalid transaction type: "+request.getTransactionType()
            );
        }

        account.setBalance(newBalance);
        account.setLastTransactionDate(LocalDateTime.now());
       Account updatedAccount = accountRepository.save(account);

       createAuditLog(request.getAccountId(), "BALANCE_UPDATE", "balance",
               oldBalance.toString(), newBalance.toString(), customerId);

       return mapToResponse(updatedAccount);
    }

    @Transactional(readOnly = true)
    public List<AccountAuditResponse> getAccountAuditHistory(Integer accountId){
        log.info("Fetching audit history for account: {}", accountId);

        List<AccountAudit> auditLogs = accountAuditRepository.findByAccountIdOrderByChangedAtDesc(accountId);

        return auditLogs.stream()
                .map(this::mapToAuditResponse)
                .collect(Collectors.toList());
    }

    // #### HELPER METHODS ####

    //Method to generate random account number
    private String generateAccountNumber(){
        Random random = new Random();
        String accountNumber;

        do{
            accountNumber = String.format("%012d", Math.abs(random.nextLong()) % 1000000000000L);
        }while(accountRepository.findByAccountNumber(accountNumber).isPresent());

        return accountNumber;
    }

    private String getClientIp(){
       String xForwardedFor  = httpServletRequest.getHeader("X-Forwarded-For");
       if(xForwardedFor != null && !xForwardedFor.isEmpty()){
           return xForwardedFor.split(",")[0];
       }
       return httpServletRequest.getRemoteAddr();
    }
    private String getUserAgent(){
        return httpServletRequest.getHeader("User-Agent");
    }

    //Method to create Audit logs
    private void createAuditLog(Integer accountId,String action, String fieldName,
                                String oldValue, String newValue, Integer changedBy){

        //Implementation to create audit log entry
        AccountAudit audit = new AccountAudit();
        audit.setAccountId(accountId);
        audit.setAction(action);
        audit.setFieldName(fieldName);
        audit.setOldValue(oldValue);
        audit.setNewValue(newValue);
        audit.setChangedBy(changedBy);
        audit.setIpAddress(getClientIp());
        audit.setUserAgent(getUserAgent());

        accountAuditRepository.save(audit);
    }

    private AccountResponse mapToResponse(Account account){
        return AccountResponse.builder()
                .accountId(account.getAccountId())
                .accountNumber(account.getAccountNumber())
                .customerId(account.getCustomerId())
                .accountType(account.getAccountType())
                .balance(account.getBalance())
                .currency(account.getCurrency())
                .accountStatus(account.getAccountStatus())
                .branch(account.getBranch())
                .ifscCode(account.getIfscCode())
                .interestRate(account.getInterestRate())
                .minimumBalance(account.getMinimumBalance())
                .overdraftLimit(account.getOverdraftLimit())
                .createdAt(account.getCreatedAt())
                .updatedAt(account.getUpdatedAt())
                .lastTransactionDate(account.getLastTransactionDate())
                .build();
    }

    private AccountAuditResponse mapToAuditResponse(AccountAudit audit){
          Account account =  accountRepository.findById(audit.getAccountId()).orElse(null);

        return AccountAuditResponse.builder()
                .auditId(audit.getAuditId())
                .accountId(audit.getAccountId())
                .accountNumber(account != null ? account.getAccountNumber() : null)
                .action(audit.getAction())
                .fieldName(audit.getFieldName())
                .oldValue(audit.getOldValue())
                .newValue(audit.getNewValue())
                .changedBy(audit.getChangedBy())
                .ipAddress(audit.getIpAddress())
                .changedAt(audit.getChangedAt())
                .build();


    }
}
