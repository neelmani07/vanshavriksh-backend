package com.vanshavriksh.backend.dto;

import java.time.LocalDate;

public record MarriageDto(
        Long id,
        Long member1Id,
        Long member2Id,
        LocalDate marriageDate,
        boolean activeStatus
) {
}
