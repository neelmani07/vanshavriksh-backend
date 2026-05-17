package com.vanshavriksh.backend.dto;

import com.vanshavriksh.backend.entity.Gender;
import java.time.LocalDate;

public record MemberDto(
        Long id,
        String fullName,
        Gender gender,
        LocalDate dateOfBirth,
        LocalDate dateOfDeath,
        String village,
        String profession,
        String photoUrl,
        String bio,
        boolean aliveStatus,
        Integer generationNumber,
        Long fatherId,
        Long motherId
) {
}
