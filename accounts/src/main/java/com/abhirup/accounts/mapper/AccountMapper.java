package com.abhirup.accounts.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.abhirup.accounts.dto.AccountDto;
import com.abhirup.accounts.model.Account;
import com.abhirup.accounts.model.Customer;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(source = "customer", target = "customerId", qualifiedByName = "customerToCustomerId")
    AccountDto mapToAccountDto(Account account);

    @Named("customerToCustomerId")
    default Integer customerToCustomerId(Customer customer) {
        if (customer == null) throw new RuntimeException("customer is null while mapping customerDto from customer");
        return customer.getCustomerId();
    }

    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "customer", ignore = true)
    Account mapToAccountWithoutCustomerRef(AccountDto account);
}
