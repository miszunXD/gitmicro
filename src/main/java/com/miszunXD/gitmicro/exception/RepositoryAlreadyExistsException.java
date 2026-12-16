package com.miszunXD.gitmicro.exception;

import org.springframework.http.HttpStatus;

public class RepositoryAlreadyExistsException extends RepositoryException {

    public RepositoryAlreadyExistsException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
