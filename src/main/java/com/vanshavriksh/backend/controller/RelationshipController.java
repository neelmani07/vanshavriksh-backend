package com.vanshavriksh.backend.controller;

import com.vanshavriksh.backend.dto.MarriageDto;
import com.vanshavriksh.backend.dto.ParentChildRelationDto;
import com.vanshavriksh.backend.entity.Marriage;
import com.vanshavriksh.backend.entity.ParentChildRelation;
import com.vanshavriksh.backend.repository.MarriageRepository;
import com.vanshavriksh.backend.repository.ParentChildRelationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class RelationshipController {

    private final MarriageRepository marriageRepository;
    private final ParentChildRelationRepository relationRepository;

    @PostMapping("/marriages")
    public MarriageDto createMarriage(@RequestBody MarriageDto dto) {
        Marriage marriage = new Marriage();
        marriage.setMember1Id(dto.member1Id());
        marriage.setMember2Id(dto.member2Id());
        marriage.setMarriageDate(dto.marriageDate());
        marriage.setActiveStatus(dto.activeStatus());
        Marriage saved = marriageRepository.save(marriage);
        return new MarriageDto(saved.getId(), saved.getMember1Id(), saved.getMember2Id(), saved.getMarriageDate(), saved.isActiveStatus());
    }

    @PostMapping("/relations/child")
    public ParentChildRelationDto createChildRelation(@RequestBody ParentChildRelationDto dto) {
        ParentChildRelation relation = new ParentChildRelation();
        relation.setParentId(dto.parentId());
        relation.setChildId(dto.childId());
        ParentChildRelation saved = relationRepository.save(relation);
        return new ParentChildRelationDto(saved.getId(), saved.getParentId(), saved.getChildId());
    }
}
