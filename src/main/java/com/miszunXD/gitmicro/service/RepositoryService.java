package com.miszunXD.gitmicro.service;

import com.miszunXD.gitmicro.client.GithubClient;
import com.miszunXD.gitmicro.client.GithubRepoResponse;
import com.miszunXD.gitmicro.dto.RepositoryDto;
import com.miszunXD.gitmicro.exception.RepositoryAlreadyExistsException;
import com.miszunXD.gitmicro.exception.RepositoryNotFoundException;
import com.miszunXD.gitmicro.mapper.RepositoryMapper;
import com.miszunXD.gitmicro.model.GitRepo;
import com.miszunXD.gitmicro.repository.GitRepoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class RepositoryService {

    private final GithubClient githubClient;
    private final RepositoryMapper repositoryMapper;
    private final GitRepoRepository gitRepoRepository;

    public RepositoryDto getRepository(String owner, String repositoryName) {
        log.info("Downloading repository details from GitHub, user: {}, repo name: {}", owner, repositoryName);
        GithubRepoResponse response = githubClient.getRepository(owner, repositoryName);
        return repositoryMapper.toDto(response);
    }

    @Transactional
    public RepositoryDto saveRepository(String owner, String repositoryName) {
        String fullName = buildFullName(owner, repositoryName);
        log.info("Saving repository {} to local database", fullName);
        validateRepositoryNotSaved(fullName);
        GithubRepoResponse response = githubClient.getRepository(owner, repositoryName);
        GitRepo saved = gitRepoRepository.save(repositoryMapper.toEntity(response));
        log.info("Repository saved, id: {}", saved.getId());
        return repositoryMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public RepositoryDto getLocalRepository(String owner, String repositoryName) {
        String fullName = buildFullName(owner, repositoryName);
        log.info("Downloading repository from database {}", fullName);
        GitRepo repo = findLocalRepository(fullName);
        return repositoryMapper.toDto(repo);
    }

    @Transactional
    public RepositoryDto updateRepository(String owner, String repositoryName) {
        String fullName = buildFullName(owner, repositoryName);
        log.info("Updating saved repository: {}", fullName);
        GitRepo repo = findLocalRepository(fullName);
        GithubRepoResponse response = githubClient.getRepository(owner, repositoryName);
        repo.update(response.description(), response.cloneUrl(), response.stars());
        log.info("Repository updated, id: {}", repo.getId());
        return repositoryMapper.toDto(repo);
    }

    @Transactional
    public void deleteRepository(String owner, String repositoryName) {
        String fullName = buildFullName(owner, repositoryName);
        log.info("Deleting repository: {}", fullName);
        GitRepo repo = findLocalRepository(fullName);
        gitRepoRepository.delete(repo);
        log.info("Repository deleted, id: {}", repo.getId());
    }

    private void validateRepositoryNotSaved(String fullName) {
        if (gitRepoRepository.existsByFullNameIgnoreCase(fullName)) {
            throw new RepositoryAlreadyExistsException("Repository already saved in database: " + fullName);
        }
    }

    private GitRepo findLocalRepository(String fullName) {
        return gitRepoRepository.findByFullNameIgnoreCase(fullName)
                .orElseThrow(() -> new RepositoryNotFoundException("Repository not found in local database!"));
    }

    private String buildFullName(String owner, String repositoryName) {
        return owner + "/" + repositoryName;
    }
}