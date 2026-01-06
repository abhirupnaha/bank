package com.abhirup.accounts.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ResourceNotFoundException
        extends RuntimeException
        implements CustomException {

    private LocalDateTime time;
    private HttpStatus status;

    public ResourceNotFoundException(String resourceName, String fieldName, String fieldValue) {
        super(String.format(
                "%s not found with given input %s: %s",
                resourceName,
                fieldName,
                fieldValue
        ));
        time = LocalDateTime.now();
        status = HttpStatus.NOT_FOUND;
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
