package com.banking.account_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="branches", schema="account_service")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="branch_id")
    private Integer branchId;

    @Column(name="branch_code", nullable=false, unique=true, length=20)
    private String branchCode;

    @Column(name="branch_name", nullable=false, length=100)
    private String branchName;

    @Column(name="ifsc_code", nullable=false, unique = true, length=11)
    private String ifscCode;

    @Column(name="address_line1", nullable=false, length=255)
    private String address_Line1;

    @Column(name="address_line2", length=255)
    private String address_Line2;

    @Column(name="city", nullable=false, length=100)
    private String city;

    @Column(name="state", nullable=false, length=100)
    private String state;

    @Column(name="postal_code", nullable=false, length=20)
    private String postalCode;

    @Column(name="country", nullable=false, length=100)
    private String country;

    @Column(name="phone_number", length=15)
    private String phoneNumber;

    @Column(name="email", length=100)
    private String email;

    @Column(name="is_active")
    private Boolean isActive = true;

    @Column(name="created_at", nullable=false, updatable=false)
    private LocalDateTime createdAt;
}
