package com.abhirup.accounts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class CustomerAccountDto {
    private String name;

    private String email;

    private String mobileNo;

    private AccountDto account;
}
