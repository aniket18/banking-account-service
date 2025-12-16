package com.banking.account_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountAuditResponse {

    private Integer auditId;
    private Integer accountId;
    private String accountNumber;
    private String action;
    private String fieldName;
    private String oldValue;
    private String newValue;
    private Integer changedBy; //customer_id
    private String ipAddress;
    private LocalDateTime changedAt;
}
