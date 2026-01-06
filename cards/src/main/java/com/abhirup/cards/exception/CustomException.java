package com.abhirup.cards.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

public interface CustomException {
    LocalDateTime getTime();

    HttpStatus getStatus();
}
