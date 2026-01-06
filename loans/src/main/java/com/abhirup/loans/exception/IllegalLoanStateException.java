package com.abhirup.loans.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class IllegalLoanStateException 
        extends IllegalStateException
        implements CustomException {
    
    private HttpStatus status;
    private LocalDateTime time;

    public IllegalLoanStateException(String fieldName, String fieldValue) {
        super(String.format("Loan become invalid for %s: %s", fieldName, fieldValue));
        time = LocalDateTime.now();
        status = HttpStatus.BAD_REQUEST;
    }
}
