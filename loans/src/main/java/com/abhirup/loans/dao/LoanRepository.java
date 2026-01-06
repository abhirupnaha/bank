package com.abhirup.loans.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhirup.loans.model.Loan;


public interface LoanRepository extends JpaRepository<Loan, Integer> {
    
    Optional<Loan> findByMobileNo(String mobileNo);
}