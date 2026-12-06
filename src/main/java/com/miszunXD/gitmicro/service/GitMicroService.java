package com.miszunXD.gitmicro.service;

import com.miszunXD.gitmicro.client.GithubClient;
import com.miszunXD.gitmicro.client.GithubRepoResponse;
import com.miszunXD.gitmicro.dto.GitDto;
import com.miszunXD.gitmicro.mapper.GitMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class GitMicroService {

    private final GithubClient githubClient;
    private final GitMapper gitMapper;

    public GitDto getRepository(String owner, String repositoryName) {
        log.info("Downloading repository details from GitHub, user: {}, repo name: {}", owner, repositoryName);
        GithubRepoResponse response = githubClient.getRepository(owner, repositoryName);
        return gitMapper.toDto(response);
    }
}