package com.illoy.userservice.exception;

import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@SuppressWarnings("NullableProblems")
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityAlreadyExistsException.class)
    public ResponseEntity<ExceptionResponse> handleEntityAlreadyExistsException(EntityAlreadyExistsException ex) {
        ExceptionResponse response = new ExceptionResponse(
                "ENTITY_ALREADY_EXISTS", ex.getMessage(), HttpStatus.CONFLICT.value(), LocalDateTime.now(), null);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
}
