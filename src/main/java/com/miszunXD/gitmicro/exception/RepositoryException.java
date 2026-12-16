package com.miszunXD.gitmicro.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class RepositoryException extends RuntimeException {

    private final HttpStatus httpStatus;

    public RepositoryException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }
}