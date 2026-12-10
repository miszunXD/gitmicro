package com.miszunXD.gitmicro.client;

import com.miszunXD.gitmicro.exception.GithubUnavailableException;
import com.miszunXD.gitmicro.exception.RepositoryException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class GitbubClientFallbackFactory implements FallbackFactory<GithubClient> {

    @Override
    public GithubClient create(Throwable cause) {
        return ((owner, repositoryName) -> {
            if (cause instanceof RepositoryException domainException) {
                throw domainException;
            }
            throw new GithubUnavailableException("Github unavailable at this time!");
        });
    }
}
