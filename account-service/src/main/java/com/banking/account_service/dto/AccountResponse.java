package com.banking.account_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL) // Include only non-null fields in JSON serialization
public class AccountResponse {

        private Integer accountId;
        private String accountNumber;
        private Integer customerId;
        private String accountType;
        private BigDecimal balance;
        private String currency;
        private String accountStatus;
        private String branch;
        private String ifscCode;
        private BigDecimal interestRate;
        private BigDecimal minimumBalance;
        private BigDecimal overdraftLimit;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private LocalDateTime lastTransactionDate;
}
