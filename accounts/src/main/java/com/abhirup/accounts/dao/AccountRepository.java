package com.abhirup.accounts.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.abhirup.accounts.model.Account;
import com.abhirup.accounts.model.Customer;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {
    
    Optional<Account> findByCustomer(Customer customer);

    @Transactional
    @Modifying
    int deleteByCustomer(Customer customer);
}
