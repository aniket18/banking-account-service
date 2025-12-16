package com.banking.account_service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountBalanceUpdateRequest {

    @NotNull(message = "Account ID is required")
    private Integer accountId;

    @NotNull(message = "Amount is required")
    private BigDecimal amount;

    @NotNull(message = "Transaction type is required")
    @Pattern(regexp = "CREDIT|DEBIT",message = "Transaction type must be either CREDIT or DEBIT")
    private String transactionType; // CREDIT or DEBIT

    @Size(max = 255, message = "Description can be at most 255 characters long")
    private String description;
}
