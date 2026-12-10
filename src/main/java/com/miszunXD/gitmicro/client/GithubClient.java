package com.miszunXD.gitmicro.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "githubClient",
        configuration = GithubClientConfig.class,
fallbackFactory = GitbubClientFallbackFactory.class)
public interface GithubClient {

    @GetMapping("/repos/{owner}/{repositoryName}")
    GithubRepoResponse getRepository(@PathVariable("owner") String owner,
                                     @PathVariable("repositoryName") String repositoryName);
}