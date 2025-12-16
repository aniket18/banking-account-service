package com.banking.account_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="account_audit", schema="account_service")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="audit_id")
    private Integer auditId;

    @Column(name="account_id", nullable = false)
    private Integer accountId;

    @Column(name="action", nullable = false, length = 50)
    private String action;

    @Column(name="field_name", length = 50)
    private String fieldName;

    @Column(name="old_value", columnDefinition = "TEXT")
    private String oldValue;

    @Column(name="new_value", columnDefinition = "TEXT")
    private String newValue;

    @Column(name="changed_by")
    private Integer changedBy; //customer_id

    @Column(name="ip_address", length = 45)
    private String ipAddress;

    @Column(name="user_agent", length = 255)
    private String userAgent;

    @Column(name="changed_at", nullable = false)
    private LocalDateTime changedAt;
}
