package com.miszunXD.gitmicro.exception;

import org.springframework.http.HttpStatus;

public class RepositoryNotFoundException extends RepositoryException {

    public RepositoryNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}