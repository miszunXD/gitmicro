package com.miszunXD.gitmicro.exception;

import org.springframework.http.HttpStatus;

public class GithubUnavailableException extends RepositoryException{

    public GithubUnavailableException(String message) {
        super(message, HttpStatus.SERVICE_UNAVAILABLE);
    }
}
