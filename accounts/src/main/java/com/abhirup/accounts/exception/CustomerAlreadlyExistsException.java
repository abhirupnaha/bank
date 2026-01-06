package com.abhirup.accounts.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CustomerAlreadlyExistsException 
        extends RuntimeException
        implements CustomException {

    private LocalDateTime time;
    private HttpStatus status;

    public CustomerAlreadlyExistsException(String msg) {
        super(msg);
        time = LocalDateTime.now();
        status = HttpStatus.BAD_REQUEST;
    }

    @Override
    public HttpStatus getStatus() {
        return status;
    }

    @Override
    public LocalDateTime getTime() {
        return time;
    }
}
