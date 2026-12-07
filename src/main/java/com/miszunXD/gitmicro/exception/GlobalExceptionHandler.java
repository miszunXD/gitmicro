package com.miszunXD.gitmicro.exception;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(GitMicroException.class)
    public ResponseEntity<ErrorMessage> handle(GitMicroException e) {
        log.error("{} ({}): {}", e.getClass().getSimpleName(), e.getHttpStatus().value(), e.getMessage());
        ErrorMessage message = new ErrorMessage(e.getMessage(), e.getHttpStatus().value(), Instant.now());
        return ResponseEntity.status(e.getHttpStatus()).body(message);
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<ErrorMessage> handleFeign(FeignException e) {
        log.error("Github Error ({}) : {}", e.status(), e.getMessage());
        ErrorMessage message = new ErrorMessage("Github unavailable", HttpStatus.SERVICE_UNAVAILABLE.value(),
                Instant.now());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(message);
    }
}