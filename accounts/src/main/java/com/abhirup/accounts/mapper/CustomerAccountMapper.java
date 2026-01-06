package com.abhirup.accounts.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.abhirup.accounts.dto.AccountDto;
import com.abhirup.accounts.dto.CustomerAccountDto;
import com.abhirup.accounts.dto.CustomerDto;

@Mapper(componentModel = "spring")
public interface CustomerAccountMapper {
    
    @Mapping(target = "account", source = "accountDto")
    CustomerAccountDto mapToCustomerAccountDto(CustomerDto customerDto, AccountDto accountDto);
}
