package com.banking.account_service.repositories;

import com.banking.account_service.entity.AccountTypeConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountTypeConfigRepository extends JpaRepository<AccountTypeConfig,Integer> {

    //Find config by account type
    Optional<AccountTypeConfig> findByAccountType(String accountType);

    //Find all active account type config
    List<AccountTypeConfig> findByIsActive(Boolean isActive);

    //Check if account type exists
    boolean existsByAccountType(String accountType);
}
