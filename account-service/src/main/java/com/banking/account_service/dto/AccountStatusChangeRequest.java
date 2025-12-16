package com.banking.account_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountStatusChangeRequest {

    @NotNull(message = "Account ID is required")
    private Integer accountId;

    @NotBlank(message = "Account status is required")
    @Pattern(regexp = "ACTIVE|INACTIVE|CLOSED|BLOCKED",
             message = "Account status must be one of the following: ACTIVE, INACTIVE, CLOSED, BLOCKED")
    private String accountStatus;

    @Size(max = 255, message = "Reason can be at most 255 characters long")
    private String reason;

}
