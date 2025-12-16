package com.banking.account_service.repositories;

import com.banking.account_service.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account,Integer> {

    //Find account by account number
    Optional<Account> findByAccountNumber(String accountNumber);

    //Find all accounts by customerId
    List<Account> findByCustomerId(Integer customerId);

    //Find account by customerId and accountStatus
    List<Account> findByCustomerIdAndAccountStatus(Integer customerId, String accountStatus);

    //Find Active accounts by customerId
    @Query("SELECT a from Account a WHERE a.customerId = :customerId AND a.accountStatus='ACTIVE'")  //JPQL - Works on Entity classes
    List<Account> findActiveAccountsByCustomerId(@Param("customerId") Integer customerId);

    //Check if customer already has an account of specific type
    boolean existsByCustomerIdAndAccountType(Integer customerId, String accountType);

    //Count accounts by customerId
    long countByCustomerId(Integer customerId);

    //Find accounts by status
    List<Account> findByAccountStatus(String accountStatus);

    //Find accounts by branch
    List<Account> findByBranch(String branch);

    //Find accounts with balance greater than
    List<Account> findByBalanceGreaterThan(BigDecimal balance);

    //Find accounts by account type
    List<Account> findByAccountType(String accountType);

    //Custom query to get total balance for a customer
    @Query("SELECT SUM(a.balance) from Account a WHERE a.customerId = :customerId AND a.accountStatus='ACTIVE'")
    BigDecimal getTotalBalanceByCustomerId(Integer customerId);

    //Find accounts with low balance (below minimum)
    @Query("SELECT a from Account a WHERE a.balance < a.minimumBalance AND a.accountStatus='ACTIVE'")
    List<Account> findAccountsWithLowBalance();

}
