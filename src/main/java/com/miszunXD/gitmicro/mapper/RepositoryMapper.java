package com.miszunXD.gitmicro.mapper;

import com.miszunXD.gitmicro.client.GithubRepoResponse;
import com.miszunXD.gitmicro.dto.RepositoryDto;
import com.miszunXD.gitmicro.model.GitRepo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RepositoryMapper {

    RepositoryDto toDto(GithubRepoResponse response);

    @Mapping(target = "id", ignore = true)
    GitRepo toEntity(GithubRepoResponse response);

    RepositoryDto toDto(GitRepo entity);
}