package com.vanshavriksh.backend.dto;

import java.util.List;

public record TreeNodeDto(
        MemberDto member,
        List<MemberDto> spouses,
        List<TreeNodeDto> children
) {
}
