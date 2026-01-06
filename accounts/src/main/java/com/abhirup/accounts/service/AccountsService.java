package com.abhirup.accounts.service;

import com.abhirup.accounts.dto.CustomerAccountDto;
import com.abhirup.accounts.dto.CustomerDto;

public interface AccountsService {
    
    void createAccount(CustomerDto customerDto);

    CustomerAccountDto fetchCustomerAccount(String mobileNo);

    void deleteAccount(String mobileNo);
}