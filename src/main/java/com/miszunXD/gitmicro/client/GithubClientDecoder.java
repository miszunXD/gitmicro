package com.miszunXD.gitmicro.client;

import com.miszunXD.gitmicro.exception.RepositoryNotFoundException;
import feign.FeignException;
import feign.Response;
import feign.RetryableException;
import feign.codec.ErrorDecoder;

import java.util.Set;

public class GithubClientDecoder implements ErrorDecoder {

    private final Set<Integer> RETRYABLE_STATUSES = Set.of(502, 503, 504);

    @Override
    public Exception decode(String methodKey, Response response) {
        FeignException exception = FeignException.errorStatus(methodKey, response);
        int status = response.status();

        if (status == 404) {
            return new RepositoryNotFoundException("Repository not found on Github!");
        }

        if (RETRYABLE_STATUSES.contains(status)) {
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