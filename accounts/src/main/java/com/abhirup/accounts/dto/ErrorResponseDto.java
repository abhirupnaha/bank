package com.abhirup.accounts.dto;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ErrorResponseDto {
    private String apiPath;

    private HttpStatus errorCode;

    private Object errorMessage;

    private LocalDateTime errorTime;
}
