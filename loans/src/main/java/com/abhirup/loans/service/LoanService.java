package com.abhirup.loans.service;

import com.abhirup.loans.dto.LoanDto;

public interface LoanService {
    void createLoan(String mobileNo);

    LoanDto fetchLoanDetails(String mobileNo);

    void payLoan(String mobileNo, int amt);
}
