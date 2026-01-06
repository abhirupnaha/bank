package com.abhirup.accounts.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.abhirup.accounts.dto.CustomerDto;
import com.abhirup.accounts.model.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    
    CustomerDto mapToCustomerDto(Customer customer);

    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "customerId", ignore = true)
    Customer mapToCustomer(CustomerDto customerDto);
}
