package com.banking.account_service.controllers;

import com.banking.account_service.dto.*;
import com.banking.account_service.services.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/banker/account")
@RequiredArgsConstructor
@Slf4j
@Tag(name="Banker Account Management", description = "APIs for banker to manage customer accounts")
public class BankerAccountController {

    private final AccountService accountService;

    /**
     * BANKER: Create a new account for customer
     * POST /api/v1/banker/account/create
     */

    @PostMapping("/create")
    @Operation(summary = "[BANKER] Create Account",
               description = "Allows banker to create a new account for a specified customer.")
    public ResponseEntity<GenericApiResponse<AccountResponse>> createAccount(@RequestParam("customerId") Integer customerId,
                                                                             @Valid @RequestBody AccountCreateRequest request){


        log.info("[BANKER] creating account for customer: {}", customerId);

        AccountResponse response = accountService.createAccount(customerId,request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(GenericApiResponse.success("Account created successfully", response));
    }

    /**
     * BANKER: Update account details (branch, ifsc, overdraft limit etc)
     * PUT /api/v1/banker/account/update
     */
    @PutMapping("/update")
    @Operation(summary = "[BANKER] Update Account",
               description = "Allows banker to update account details for a specified customer.")
    public ResponseEntity<GenericApiResponse<AccountResponse>> updateAccount(@RequestParam("customerId") Integer customerId,
                                                                            @Valid @RequestBody AccountUpdateRequest request){

        log.info("[BANKER] updating account for customer: {}", customerId);
        AccountResponse response = accountService.updateAccount(customerId,request);
        return ResponseEntity.ok(GenericApiResponse.success("Account updated successfully", response));

    }

    /**
     * BANKER: Update account status for customer[ACTIVE/INACTIVE/BLOCKED/CLOSED]
     * PUT: /api/v1/banker/account/status
     */

    @PutMapping("/status")
    @Operation(summary = "[BANKER] Update Account Status",
               description = "Allows banker to update account status for a specified customer.")
    public ResponseEntity<GenericApiResponse<AccountResponse>> updateAccountStatus(@RequestParam("customerId") Integer customerId,
                                                                                   @Valid @RequestBody AccountStatusChangeRequest request){
        log.info("[BANKER] updating account status for customer: {}", customerId);

       AccountResponse response = accountService.updateAccountStatus(customerId,request);

       return ResponseEntity.ok(GenericApiResponse.success("Account status updated successfully",
               response));
    }

    /**
     * BANKER: Manually adjust account balance for customer
     * PUT: /api/v1/banker/account/balance/adjust
     */

    @PutMapping("/balance/adjust")
    @Operation(summary = "[BANKER] Adjust Account Balance",
               description = "Allows banker to manually adjust account balance for a specified customer.")
    public ResponseEntity<GenericApiResponse<AccountResponse>> adjustAccountBalance(@RequestParam("customerId") Integer customerId,
                                                                                    @Valid @RequestBody AccountBalanceUpdateRequest request){
        log.info("[BANKER] adjusting account balance for customer: {}",customerId);

        AccountResponse response = accountService.updateBalance(customerId, request);

        return ResponseEntity.ok(GenericApiResponse.success("Account balance adjusted successfully", response));
    }

    /**
     * BANKER: Get all accounts [Admin Dashboard]
     * GET: /api/v1/banker/account/all
     */

    @GetMapping("/all")
    @Operation(summary = "[BANKER] Get All Accounts",
               description = "Allows banker to retrieve all customer accounts.")
    public ResponseEntity<GenericApiResponse<List<AccountResponse>>> getAllAccounts(){

        log.info("[BANKER] fetching all accounts");
        List<AccountResponse> accounts = accountService.getAllAccounts();

        return ResponseEntity.ok(GenericApiResponse.success("All accounts fetched successfully",
                accounts));
    }

    /**
     * BANKER: Get all accounts for a specified customer
     * GET: /api/v1/banker/account/customer/{customer_id}
     */

    @GetMapping("/customer/{customer_id}")
    @Operation(summary = "[BANKER] Get Customer Accounts",
               description = "Allows banker to retrieve all accounts for a specified customer.")
    public ResponseEntity<GenericApiResponse<List<AccountResponse>>> getCustomerAccounts(@PathVariable("customer_id")
                                                                                             Integer customerId){

        log.info("[BANKER] fetching accounts for customer: {}", customerId);

        List<AccountResponse> accounts = accountService.getAllAccountsByCustomer(customerId);

        return ResponseEntity.ok(GenericApiResponse.success("Customer accounts fetched" +
                "successfully", accounts));
    }

    /**
     * BANKER: Get account by ID
     * GET: /api/v1/banker/account/{account_id}
     */

    @GetMapping("/{account_id}")
    @Operation(summary = "[BANKER] Get Account By ID",
               description = "Allows banker to retrieve account details by account ID for a specified customer.")
    public ResponseEntity<GenericApiResponse<AccountResponse>> getAccountById(@PathVariable("account_id") Integer accountId,
                                                                              @RequestParam("customer_id") Integer customerId){
        log.info("[BANKER] fetching account: {} for customer: {}", accountId, customerId);

        AccountResponse response = accountService.getAccountById(customerId,accountId);


        return ResponseEntity.ok(GenericApiResponse.success("Account fetched successfully", response));
    }

    /**
     * BANKER: Get Account audit trails
     * GET: /api/v1/banker/account/{account_id}/audit
     */

    @GetMapping("/{account_id}/audit")
    @Operation(summary = "[BANKER] Get Account Audit History",
               description = "Allows banker to retrieve audit history for a specified account.")
    public ResponseEntity<GenericApiResponse<List<AccountAuditResponse>>> getAccountAuditHistory(@PathVariable("account_id")
                                                                                                 Integer accountId){

            log.info("[BANKER] fetching audit history for account: {}", accountId);

          List<AccountAuditResponse> auditHistory =  accountService.getAccountAuditHistory(accountId);

          return ResponseEntity.ok(GenericApiResponse.success("Account audit history fetched successfully", auditHistory));

    }

    /**
     * BANKER: Close/Delete account for customer
     * DELETE: /api/v1/banker/account/{account_id}
     */
    @DeleteMapping("/{account_id}")
    @Operation(summary = "[BANKER] Close Account",
               description = "Allows banker to close/delete a specified account for a customer.")
    public ResponseEntity<GenericApiResponse<Void>> closeAccount(@RequestParam("customer_id") Integer customerId,
                                                                 @PathVariable("account_id") Integer accountId){

        log.info("[BANKER] closing account for customer:{}", customerId);
        accountService.deleteAccount(customerId, accountId);

        return ResponseEntity.ok(GenericApiResponse.success("Account closed successfully", null));
    }

    /**
     * BANKER: Search account by criteria
     * GET: /api/v1/banker/account/search
     */

    @GetMapping("/search")
    @Operation(summary = "[BANKER] Search Accounts",
               description = "Allows banker to search for accounts based on various criteria such as account number, customer name, and branch.")
    public ResponseEntity<GenericApiResponse<List<AccountResponse>>> searchAccounts(
                                @RequestParam(value = "accountNumber", required = false) String accountNumber,
                                @RequestParam(value = "customerName",required = false) String customerName,
                                @RequestParam(value = "branch", required = false) String branch){

        log.info("[BANKER] searching accounts with criteria");

        //Implement search logic in service
        List<AccountResponse> response = accountService.getAllAccounts();

        return ResponseEntity.ok(GenericApiResponse.success("Accounts fetched successfully", response));

    }

}
