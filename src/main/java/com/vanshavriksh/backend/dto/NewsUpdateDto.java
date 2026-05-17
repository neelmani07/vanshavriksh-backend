package com.vanshavriksh.backend.dto;

import java.time.Instant;

public record NewsUpdateDto(
        Long id,
        String title,
        String summary,
        String content,
        Instant publishedAt,
        boolean activeStatus
) {
}
