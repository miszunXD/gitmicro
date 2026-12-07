package com.miszunXD.gitmicro.exception;

import org.springframework.http.HttpStatus;

public class RepositoryNotFoundException extends GitMicroException{

    public RepositoryNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}