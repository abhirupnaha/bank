package com.abhirup.accounts.exception;

import java.time.LocalDateTime;

import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.abhirup.accounts.dto.ErrorResponseDto;

@ControllerAdvice
@Order(2)
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleException(
        Exception e,
        WebRequest webRequest
    ) {
        e.printStackTrace();
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(webRequest.getDescription(false))
                .errorCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .errorMessage(e.getMessage())
                .errorTime(LocalDateTime.now())
                .build(),
            HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
    
    @ExceptionHandler(CustomerAlreadlyExistsException.class)
    public ResponseEntity<ErrorResponseDto> handleCustomerAlreadyExistsException(
        CustomerAlreadlyExistsException ce,
        WebRequest webRequest
    ) {
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(webRequest.getDescription(false))
                .errorCode(ce.getStatus())
                .errorMessage(ce.getMessage())
                .errorTime(ce.getTime())
                .build(),
            ce.getStatus()
        );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleResourceNotFoundException(
        ResourceNotFoundException re,
        WebRequest webRequest
    ) {
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(webRequest.getDescription(false))
                .errorCode(re.getStatus())
                .errorMessage(re.getMessage())
                .errorTime(re.getTime())
                .build(),
            re.getStatus()
        );
    }
}
