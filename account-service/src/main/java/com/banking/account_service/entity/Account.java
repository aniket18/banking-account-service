package com.banking.account_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="accounts", schema="account_service")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="account_id")
    private Integer accountId;

    @Column(name="account_number", nullable = false, unique = true, length = 20)
    private String accountNumber;

    @Column(name = "customer_id", nullable = false)
    private Integer customerId;

    @Column(name="account_type", nullable = false, length = 20)
    private String accountType;//SAVINGS, CURRENT, FIXED_DEPOSIT, RECURRING_DEPOSIT, SALARY

    @Column(name="balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(name="currency", nullable = false, length = 3)
    private String currency;

    @Column(name="account_status", nullable = false, length = 20)
    private String accountStatus = "ACTIVE";//ACTIVE, INACTIVE, CLOSED, BLOCKED

    @Column(name="branch", nullable = false, length = 50)
    private String branch;

    @Column(name="ifsc_code", nullable = false, length = 11)
    private String ifscCode;

    @Column(name="interest_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate = BigDecimal.ZERO;

    @Column(name="minimum_balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal minimumBalance = BigDecimal.ZERO;

    @Column(name="overdraft_limit", nullable = false, precision = 15, scale = 2)
    private BigDecimal overdraftLimit = BigDecimal.ZERO;

    @CreationTimestamp
    @Column(name="created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name="updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name="last_transaction_date")
    private LocalDateTime lastTransactionDate;

}
