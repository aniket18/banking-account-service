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
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountSummaryResponse {

    private Integer customerId;
    private String customerName;
    private String email;
    private Integer totalAccounts;
    private Integer activeAccounts;
    private Integer inactiveAccounts;
    private Integer closedAccounts;
    private BigDecimal totalActiveBalance;
    private  BigDecimal totalBalance;
}
