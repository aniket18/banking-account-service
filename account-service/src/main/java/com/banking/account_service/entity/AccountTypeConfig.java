package com.banking.account_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="account_type_config", schema="account_service")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountTypeConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="config_id")
    private Integer configId;

    @Column(name="account_type", nullable = false, unique = true, length = 50)
    private String accountType;

    @Column(name="minimum_balance", precision = 15, scale = 2)
    private BigDecimal minimumBalance = BigDecimal.ZERO;

    @Column(name="interest_rate", precision = 5, scale = 2)
    private BigDecimal interestRate = BigDecimal.ZERO;

    @Column(name="monthly_maintenance_fee", precision = 10, scale = 2)
    private BigDecimal monthlyMaintenanceFee = BigDecimal.ZERO;

    @Column(name = "max_withdrawals_per_month")
    private Integer maxWithdrawalsPerMonth = 0;

    @Column(name="overdraft_allowed")
    private Boolean overdraftAllowed = false;

    @Column(name="is_active")
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name="created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    private LocalDateTime updatedAt;
}
