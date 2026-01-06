package com.abhirup.loans.service.impl;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.abhirup.loans.constant.LoanConstant;
import com.abhirup.loans.dao.LoanRepository;
import com.abhirup.loans.dto.LoanDto;
import com.abhirup.loans.exception.IllegalLoanStateException;
import com.abhirup.loans.exception.LoanAlreadyExistsException;
import com.abhirup.loans.exception.ResourceNotFoundException;
import com.abhirup.loans.mapper.LoanMapper;
import com.abhirup.loans.model.Loan;
import com.abhirup.loans.service.LoanService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepo;
    private final LoanMapper loanMapper;

    @Override
    public void createLoan(String mobileNo) {
        if (loanRepo.findByMobileNo(mobileNo).isPresent())
            throw new LoanAlreadyExistsException("Loan already registered with given mobileNumber " + mobileNo);
        loanRepo.save(createNewLoan(mobileNo));
    }

    private Loan createNewLoan(String mobileNo) {
        Loan loan = new Loan();
        long randomLoanNumber = 100000000000L + new Random().nextInt(900000000);
        loan.setLoanNo(String.valueOf(randomLoanNumber));
        loan.setMobileNo(mobileNo);
        loan.setLoanType(LoanConstant.HOME_LOAN);
        loan.setTotalLoan(LoanConstant.NEW_LOAN_LIMIT);
        loan.setAmountPaid(0);
        loan.setOutstandingAmount(LoanConstant.NEW_LOAN_LIMIT);
        return loan;
    }

    public LoanRepository getLoandRepo() {
        return loanRepo;
    }

    @Override
    public LoanDto fetchLoanDetails(String mobileNo) {
        Loan l = loanRepo.findByMobileNo(mobileNo).orElseThrow(
            () -> new ResourceNotFoundException("Loan", "mobileNo", mobileNo)
        );
        return loanMapper.mapToLoanDto(l);
    }

    @Transactional
    @Override
    public void payLoan(String mobileNo, int amt) {
        Loan l = loanRepo.findByMobileNo(mobileNo).orElseThrow(
            () -> new ResourceNotFoundException("Loan", "mobileNo", mobileNo)
        );
        if (amt > l.getOutstandingAmount())
            throw new IllegalLoanStateException("amt", String.valueOf(amt));

        l.setAmountPaid(l.getAmountPaid() + amt);
        l.setOutstandingAmount(l.getOutstandingAmount() - amt);
        // redundant. not required because of @Transactional
        // loanRepo.save(l);
    }
}
