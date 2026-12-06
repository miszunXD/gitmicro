package com.miszunXD.gitmicro.mapper;

import com.miszunXD.gitmicro.client.GithubRepoResponse;
import com.miszunXD.gitmicro.dto.GitDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GitMapper {

    GitDto toDto(GithubRepoResponse response);
}