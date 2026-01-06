package com.abhirup.accounts.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import com.abhirup.accounts.model.Customer;


public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    
    Optional<Customer> findByMobileNo(String mobileNo);

    @Transactional
    @Modifying
    int deleteByMobileNo(String mobileNo);
}
