package com.miszunXD.gitmicro.mapper;

import com.miszunXD.gitmicro.client.GithubRepoResponse;
import com.miszunXD.gitmicro.dto.GitDto;
import com.miszunXD.gitmicro.model.GitRepo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GitMapper {

    GitDto toDto(GithubRepoResponse response);

    @Mapping(target = "id", ignore = true)
    GitRepo toEntity(GithubRepoResponse response);

    GitDto toDto(GitRepo entity);
}