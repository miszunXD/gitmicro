package com.miszunXD.gitmicro.controller;

import com.miszunXD.gitmicro.dto.RepositoryDto;
import com.miszunXD.gitmicro.service.RepositoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/repositories")
public class RepositoryController {

    private final RepositoryService repositoryService;

    @GetMapping("/{owner}/{repositoryName}")
    public RepositoryDto getRepository(@PathVariable String owner, @PathVariable String repositoryName) {
        log.info("REQUEST GET /repositories/{}/{}", owner, repositoryName);
        RepositoryDto response = repositoryService.getRepository(owner, repositoryName);
        log.info("RESPONSE GET /repositories/{}/{} | 200", owner, repositoryName);
        return response;
    }

    @PostMapping("/{owner}/{repositoryName}")
    @ResponseStatus(HttpStatus.CREATED)
    public RepositoryDto saveRepository(@PathVariable String owner, @PathVariable String repositoryName) {
        log.info("REQUEST POST /repositories/{}/{}", owner, repositoryName);
        RepositoryDto response = repositoryService.saveRepository(owner, repositoryName);
        log.info("RESPONSE POST /repositories/{}/{} | 201", owner, repositoryName);
        return response;
    }

    @PutMapping("/{owner}/{repositoryName}")
    public RepositoryDto updateRepository(@PathVariable String owner, @PathVariable String repositoryName) {
        log.info("REQUEST PUT /repositories/{}/{}", owner, repositoryName);
        RepositoryDto response = repositoryService.updateRepository(owner, repositoryName);
        log.info("RESPONSE PUT /repositories/{}/{} | 200", owner, repositoryName);
        return response;
    }

    @DeleteMapping("/{owner}/{repositoryName}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRepository(@PathVariable String owner, @PathVariable String repositoryName) {
        log.info("REQUEST DELETE /repositories/{}/{}", owner, repositoryName);
        repositoryService.deleteRepository(owner, repositoryName);
        log.info("RESPONSE DELETE /repositories/{}/{} | 204", owner, repositoryName);
    }
}