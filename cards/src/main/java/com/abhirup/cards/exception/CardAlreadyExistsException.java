package com.abhirup.cards.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CardAlreadyExistsException
        extends RuntimeException
        implements CustomException {

    private HttpStatus status;
    private LocalDateTime time;
    
    public CardAlreadyExistsException(String msg) {
        super(msg);
        time = LocalDateTime.now();
        status = HttpStatus.BAD_REQUEST;
    }
}
