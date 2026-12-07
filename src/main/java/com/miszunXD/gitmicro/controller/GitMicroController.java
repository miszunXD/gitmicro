package com.miszunXD.gitmicro.controller;

import com.miszunXD.gitmicro.dto.GitDto;
import com.miszunXD.gitmicro.service.GitMicroService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/{owner}/{repositoryName}")
    @ResponseStatus(HttpStatus.CREATED)
    public GitDto saveRepository(@PathVariable String owner, @PathVariable String repositoryName) {
        log.info("REQUEST POST /repositories/{}/{}", owner, repositoryName);
        GitDto response = gitMicroService.saveRepository(owner, repositoryName);
        log.info("RESPONSE POST /repositories/{}/{} | 201", owner, repositoryName);
        return response;
    }
}