package com.miszunXD.gitmicro.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "githubClient",
        url = "${github.api.url}",
        configuration = com.miszunXD.gitmicro.client.GithubClientConfig.class)
public interface GithubClient {

    @GetMapping("/repos/{owner}/{repositoryName}")
    GithubRepoResponse getRepository(@PathVariable("owner") String owner,
                                     @PathVariable("repositoryName") String repositoryName);
}