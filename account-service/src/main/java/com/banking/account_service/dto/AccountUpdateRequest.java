package com.banking.account_service.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountUpdateRequest {

    @NotNull(message = "Account ID is required")
    private Integer accountId;

    @Pattern(regexp = "ACTIVE|INACTIVE|CLOSED|BLOCKED",
             message = "Account status must be one of the following: ACTIVE, INACTIVE, CLOSED, BLOCKED")
    private String accountStatus;

    private String branchCode;

    @Pattern(regexp = "^[A-Z]{4}0[A-Z0-9]{6}$", message = "IFSC code must be valid")
    private String ifscCode;

    @DecimalMin(value = "0.0", message = "Minimum balance must be non-negative")
    private BigDecimal overdraftLimit;
}
