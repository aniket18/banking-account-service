package com.banking.account_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)  // Include only non-null fields in JSON serialization
public class AccountTypeConfigResponse {

    private Integer configId;
    private String accountType;
    private BigDecimal minimumBalance;
    private BigDecimal interestRate;
    private BigDecimal monthlyMaintenanceFee;
    private Integer maxWithdrawalPerMonth;
    private Boolean overdraftAllowed;
    private Boolean isActive;
}
