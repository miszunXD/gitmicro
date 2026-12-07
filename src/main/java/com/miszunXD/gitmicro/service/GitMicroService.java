package com.miszunXD.gitmicro.service;

import com.miszunXD.gitmicro.client.GithubClient;
import com.miszunXD.gitmicro.client.GithubRepoResponse;
import com.miszunXD.gitmicro.dto.GitDto;
import com.miszunXD.gitmicro.exception.RepositoryAlreadyExistsException;
import com.miszunXD.gitmicro.exception.RepositoryNotFoundException;
import com.miszunXD.gitmicro.mapper.GitMapper;
import com.miszunXD.gitmicro.model.GitRepo;
import com.miszunXD.gitmicro.repository.GitRepoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class GitMicroService {

    private final GithubClient githubClient;
    private final GitMapper gitMapper;
    private final GitRepoRepository gitRepoRepository;

    public GitDto getRepository(String owner, String repositoryName) {
        log.info("Downloading repository details from GitHub, user: {}, repo name: {}", owner, repositoryName);
        GithubRepoResponse response = githubClient.getRepository(owner, repositoryName);
        return gitMapper.toDto(response);
    }

    @Transactional
    public GitDto saveRepository(String owner, String repositoryName) {
        String fullName = owner + "/" + repositoryName;
        log.info("Saving repository {} to local database", fullName);
        validateRepositoryNotSaved(fullName);
        GithubRepoResponse response = githubClient.getRepository(owner, repositoryName);
        GitRepo saved = gitRepoRepository.save(gitMapper.toEntity(response));
        log.info("Repository saved, id: {}", saved.getId());
        return gitMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public GitDto getLocalRepository(String owner, String repositoryName) {
        String fullName = owner + "/" + repositoryName;
        log.info("Downloading repository from database {}", fullName);
        GitRepo repo = gitRepoRepository.findByFullNameIgnoreCase(fullName)
                .orElseThrow(() -> new RepositoryNotFoundException("Repository not found in local database"));
        return gitMapper.toDto(repo);
    }

    private void validateRepositoryNotSaved(String fullName) {
        if (gitRepoRepository.existsByFullNameIgnoreCase(fullName)) {
            throw new RepositoryAlreadyExistsException("Repository already saved in database: " + fullName);
        }
    }
}