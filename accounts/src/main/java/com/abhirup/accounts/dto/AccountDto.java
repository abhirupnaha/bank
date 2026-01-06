package com.abhirup.accounts.dto;

import com.abhirup.accounts.constant.AccountType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class AccountDto {
    
    @NotNull(message = "account no cannot be null")
    private Long accountNo;

    @NotBlank(message = "branch address cannot be null or empty")
    private String branchAddress;

    @NotNull(message = "account type cannot be null")
    private AccountType accountType;

    private Long customerId;
}
