package com.miszunXD.gitmicro.client;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record GithubRepoResponse(
        @JsonProperty("full_name") String fullName,
        String description,
        @JsonProperty("clone_url") String cloneUrl,
        @JsonProperty("stargazers_count") int stars,
        @JsonProperty("created_at")Instant createdAt
        ) {
}