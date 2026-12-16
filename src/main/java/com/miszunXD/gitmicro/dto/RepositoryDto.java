package com.miszunXD.gitmicro.dto;

import java.time.Instant;

public record RepositoryDto(String fullName, String description, String cloneUrl, int stars, Instant createdAt) {
}