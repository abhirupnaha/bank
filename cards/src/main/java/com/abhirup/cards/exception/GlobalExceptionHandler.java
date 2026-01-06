package com.abhirup.cards.exception;

import java.time.LocalDateTime;

import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.abhirup.cards.dto.ErrorResponseDto;


@ControllerAdvice
@Order(2)
public class GlobalExceptionHandler {
    
    @ExceptionHandler(CardAlreadyExistsException .class)
    public ResponseEntity<ErrorResponseDto> handleLoadnAlreadyExistsException(
        CardAlreadyExistsException ce,
        WebRequest request
    ) {
        System.out.println("LoanAlreadyExistsException occured");
        // ce.printStackTrace();
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(request.getDescription(false))
                .errorCode(ce.getStatus())
                .errorMessage(ce.getMessage())
                .errorTime(ce.getTime())
                .build(),
            HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleLoadnAlreadyExistsException(
        ResourceNotFoundException re,
        WebRequest request
    ) {
        System.out.println("ResourceNotFoundException occured");
        // re.printStackTrace();
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(request.getDescription(false))
                .errorCode(re.getStatus())
                .errorMessage(re.getMessage())
                .errorTime(re.getTime())
                .build(),
            HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleException(
        Exception e,
        WebRequest request
    ) {
        System.out.println("unhandled exception occured");
        e.printStackTrace();
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(request.getDescription(false))
                .errorCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .errorMessage(e.getMessage())
                .errorTime(LocalDateTime.now())
                .build(),
            HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
