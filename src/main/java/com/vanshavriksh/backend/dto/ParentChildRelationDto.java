package com.vanshavriksh.backend.dto;

public record ParentChildRelationDto(
        Long id,
        Long parentId,
        Long childId
) {
}
