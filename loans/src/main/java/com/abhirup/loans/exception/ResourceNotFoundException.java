package com.abhirup.loans.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ResourceNotFoundException
        extends RuntimeException
        implements CustomException {
    
    private HttpStatus status;
    private LocalDateTime time;

    public ResourceNotFoundException(String resourceName, String fieldName, String fieldValue) {
        super(String.format("%s not found with %s: %s", resourceName, fieldName, fieldValue));
        time = LocalDateTime.now();
        status = HttpStatus.BAD_REQUEST;
    }
}
