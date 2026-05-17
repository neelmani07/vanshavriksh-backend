package com.vanshavriksh.backend.dto;

import java.time.Instant;

public record GalleryImageDto(
        Long id,
        String title,
        String description,
        String imageUrl,
        String uploadedBy,
        Instant createdAt
) {
}
