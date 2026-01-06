package com.abhirup.loans.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.abhirup.loans.dto.LoanDto;
import com.abhirup.loans.model.Loan;

@Mapper(componentModel = "spring")
public interface LoanMapper {
    
    LoanDto mapToLoanDto(Loan loan);

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "loanId", ignore = true)
    Loan mapToLoan(LoanDto loanDto);
}
