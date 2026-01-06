package com.abhirup.loans.dto;

import com.abhirup.loans.constant.LoanType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class LoanDto {
    
    @NotBlank(message = "loans mobile no cannot be null, empty or blank")
    @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
    private String mobileNo;

    @NotBlank(message = "loans no cannot be null, empty or blank")
    private String loanNo;

    @NotNull(message = "loans mobile no cannot be null")
    private LoanType loanType;

    @NotNull(message = "total loan amoount cannot be null")
    @PositiveOrZero(message = "total loan amount cannot be less than zero")
    private Integer totalLoan;

    @NotNull(message = "loan amoount paid cannot be null")
    @PositiveOrZero(message = "loan amount paid cannot be less than zero")
    private Integer amountPaid;

    @NotNull(message = "oustanding loan amount cannot be null")
    @PositiveOrZero(message = "oustanding loan amount cannot be less than zero")
    private Integer outstandingAmount;
}
