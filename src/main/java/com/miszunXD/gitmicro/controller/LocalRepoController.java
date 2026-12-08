package com.miszunXD.gitmicro.controller;

import com.miszunXD.gitmicro.dto.RepositoryDto;
import com.miszunXD.gitmicro.service.RepositoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/local/repositories")
public class LocalRepoController {

    private final RepositoryService repositoryService;

    @GetMapping("/{owner}/{repositoryName}")
    public RepositoryDto getLocalRepository(@PathVariable String owner, @PathVariable String repositoryName) {
        log.info("REQUEST GET /local/repositories/{}/{}", owner, repositoryName);
        RepositoryDto response = repositoryService.getLocalRepository(owner, repositoryName);
        log.info("RESPONSE GET /local/repositories/{}/{} | 200", owner, repositoryName);
        return response;
    }
}