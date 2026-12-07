package com.miszunXD.gitmicro.exception;

import org.springframework.http.HttpStatus;

public class RepositoryAlreadyExistsException extends GitMicroException{

    public RepositoryAlreadyExistsException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
