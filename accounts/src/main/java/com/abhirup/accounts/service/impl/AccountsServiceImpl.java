package com.abhirup.accounts.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.abhirup.accounts.constant.AccountsConstant;
import com.abhirup.accounts.dao.AccountRepository;
import com.abhirup.accounts.dao.CustomerRepository;
import com.abhirup.accounts.dto.CustomerAccountDto;
import com.abhirup.accounts.dto.CustomerDto;
import com.abhirup.accounts.exception.CustomerAlreadlyExistsException;
import com.abhirup.accounts.exception.ResourceNotFoundException;
import com.abhirup.accounts.mapper.AccountMapper;
import com.abhirup.accounts.mapper.CustomerAccountMapper;
import com.abhirup.accounts.mapper.CustomerMapper;
import com.abhirup.accounts.model.Account;
import com.abhirup.accounts.model.Customer;
import com.abhirup.accounts.service.AccountsService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountsServiceImpl implements AccountsService {

    private final CustomerRepository customerRepo;
    private final AccountRepository accountRepo;
    private final CustomerMapper customerMapper;
    private final AccountMapper accountMapper;
    private final CustomerAccountMapper customerAccountMapper;

    @Override
    @Transactional
    public void createAccount(CustomerDto customerDto) {
        Customer customer = createCustomer(customerDto);
        Account account = new Account();
        account.setAccountType(AccountsConstant.SAVING);
        account.setBranchAddress(AccountsConstant.ADDRESS);
        account.setCustomer(customer);

        accountRepo.save(account);
    }

    private Customer createCustomer(CustomerDto customerDto) {
        if (customerRepo.findByMobileNo(customerDto.getMobileNo()).isPresent())
            throw new CustomerAlreadlyExistsException(String.format(
                "Customer will mobile number %s already exists", 
                customerDto.getMobileNo()
            ));
        return customerRepo.save(customerMapper.mapToCustomer(customerDto));
    }

    @Override
    public CustomerAccountDto fetchCustomerAccount(String mobileNo) {
        Customer customer = customerRepo.findByMobileNo(mobileNo).orElseThrow(
            () -> new ResourceNotFoundException("Customer", "mobileNo", mobileNo)
        );
        Account account = accountRepo.findByCustomer(customer).orElseThrow(
            () -> new ResourceNotFoundException(
                "Account", 
                "Customer",
                String.format("Customer(mobileNo: %s)", customer.getMobileNo())
            )
        );
        return customerAccountMapper.mapToCustomerAccountDto(
            customerMapper.mapToCustomerDto(customer), 
            accountMapper.mapToAccountDto(account)
        );
    }

    @Override
    @Transactional
    public void deleteAccount(String mobileNo) {
        Customer c = customerRepo.findByMobileNo(mobileNo).orElseThrow(
            () -> new ResourceNotFoundException("Customer", "mobileNo", mobileNo)
        );
        accountRepo.deleteByCustomer(c);
        customerRepo.delete(c);
    }
}
