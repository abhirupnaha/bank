package com.abhirup.loans.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class LoanAlreadyExistsException
        extends RuntimeException
        implements CustomException {

    private HttpStatus status;
    private LocalDateTime time;

    public LoanAlreadyExistsException(String msg) {
        super(msg);
        status = HttpStatus.BAD_REQUEST;
        time = LocalDateTime.now();
    }
}
