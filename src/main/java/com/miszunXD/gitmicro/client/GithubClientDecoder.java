package com.miszunXD.gitmicro.client;

import com.miszunXD.gitmicro.exception.RepositoryNotFoundException;
import feign.FeignException;
import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;

public class GithubClientDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        FeignException exception = FeignException.errorStatus(methodKey, response);
        int status = response.status();

        if (status == 404) {
            return new RepositoryNotFoundException("Repository not found on Github!");
        }

        if (status >= 500) {
            return new RetryableException(
                    status,
                    exception.getMessage(),
                    response.request().httpMethod(),
                    exception,
                    response.request());
        }
        return exception;
    }
}