package com.miszunXD.gitmicro.controller;

import com.miszunXD.gitmicro.dto.GitDto;
import com.miszunXD.gitmicro.service.GitMicroService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/repositories")
public class GitMicroController {

    private final GitMicroService gitMicroService;

    @GetMapping("/{owner}/{repositoryName}")
    public GitDto getRepository(@PathVariable String owner, @PathVariable String repositoryName) {
        log.info("REQUEST GET /repositories/{}/{}", owner, repositoryName);
        GitDto response = gitMicroService.getRepository(owner, repositoryName);
        log.info("RESPONSE GET /repositories/{}/{} | 200", owner, repositoryName);
        return response;
    }
}