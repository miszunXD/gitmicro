package com.miszunXD.gitmicro.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class GitMicroException extends RuntimeException{

    private final HttpStatus httpStatus;

    public GitMicroException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }
}