package com.banking.account_service.repositories;

import com.banking.account_service.entity.AccountAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AccountAuditRepository extends JpaRepository<AccountAudit,Integer> {

    //Find audit logs by Account ID
    List<AccountAudit> findByAccountIdOrderByChangedAtDesc(Integer accountId);

    //Find audit logs by action
    List<AccountAudit> findByAction(String action);

    //Find audit logs by changedBy (Customer ID)
    List<AccountAudit> findByChangedBy(Integer changedBy);

    //Find audit logs within date range
    List<AccountAudit> findByChangedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    //Find recent audit logs
    List<AccountAudit> findTop100ByOrderByChangedAtDesc();
}
