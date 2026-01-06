package com.abhirup.cards.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.abhirup.cards.dto.ErrorResponseDto;

@ControllerAdvice
@Order(1)
public class GlobalValidationExceptionHandler extends ResponseEntityExceptionHandler {

    // while data binding
    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
        MethodArgumentNotValidException ex,
        HttpHeaders headers, 
        HttpStatusCode status, 
        WebRequest request
    ) {
        Map<String, String> validationErrors = new HashMap<>();
        List<ObjectError> errorList = ex.getBindingResult().getAllErrors();

        errorList.forEach(error -> {
            FieldError fieldError = (FieldError) error;
            validationErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        System.out.println("validation error: MethodArgumentNotValidException");

        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(request.getDescription(false))
                .errorCode(HttpStatus.BAD_REQUEST)
                .errorMessage(validationErrors)
                .errorTime(LocalDateTime.now())
                .build(),
            HttpStatus.BAD_REQUEST
        );
    }

    // while method invokatioin
    @Override
    protected @Nullable ResponseEntity<Object> handleHandlerMethodValidationException(
        HandlerMethodValidationException ex, 
        HttpHeaders headers, 
        HttpStatusCode status, 
        WebRequest request
    ) {
        Map<String, String> validationError = new HashMap<>();
        List<ParameterValidationResult> parameterValidationResultList = ex.getParameterValidationResults();

        parameterValidationResultList.forEach(result -> {
            String paramName = result.getMethodParameter().getParameterName();
            result.getResolvableErrors().forEach(
                error -> validationError.put(paramName, error.getDefaultMessage())
            );
        });

        System.out.println("validation error: HandlerMethodValidationException");
        
        return new ResponseEntity<>(
            ErrorResponseDto.builder()
                .apiPath(request.getDescription(false))
                .errorCode(HttpStatus.BAD_REQUEST)
                .errorMessage(validationError)
                .errorTime(LocalDateTime.now())
                .build(),
            HttpStatus.BAD_REQUEST
        );
    }

    
}
