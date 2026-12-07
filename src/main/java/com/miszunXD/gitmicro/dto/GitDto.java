package com.miszunXD.gitmicro.dto;

import java.time.Instant;

public record GitDto(String fullName, String description, String cloneUrl, int stars, Instant createdAt) {
}