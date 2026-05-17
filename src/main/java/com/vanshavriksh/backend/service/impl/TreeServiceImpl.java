package com.vanshavriksh.backend.service.impl;

import com.vanshavriksh.backend.dto.MemberDto;
import com.vanshavriksh.backend.dto.TreeNodeDto;
import com.vanshavriksh.backend.entity.Member;
import com.vanshavriksh.backend.repository.MarriageRepository;
import com.vanshavriksh.backend.repository.MemberRepository;
import com.vanshavriksh.backend.repository.ParentChildRelationRepository;
import com.vanshavriksh.backend.service.TreeService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class TreeServiceImpl implements TreeService {

    private final MemberRepository memberRepository;
    private final MarriageRepository marriageRepository;
    private final ParentChildRelationRepository relationRepository;

    @Override
    @Cacheable(value = "treeByRoot", key = "T(String).valueOf(#rootId).concat(':').concat(T(String).valueOf(#depth == null ? -1 : #depth))")
    public TreeNodeDto getTreeByRoot(Long rootId, Integer depth) {
        Member root = memberRepository.findById(rootId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Root member not found"));
        return buildNode(root, new HashSet<>(), depth == null ? Integer.MAX_VALUE : Math.max(depth, 0));
    }

    @Override
    public List<TreeNodeDto> getChildren(Long parentId, Integer depth) {
        memberRepository.findById(parentId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Parent member not found"));
        int remainingDepth = depth == null ? 1 : Math.max(depth, 0);
        return relationRepository.findByParentId(parentId).stream()
                .map(relation -> memberRepository.findById(relation.getChildId()))
                .filter(java.util.Optional::isPresent)
                .map(java.util.Optional::get)
                .map(child -> buildNode(child, new HashSet<>(), remainingDepth))
                .toList();
    }

    private TreeNodeDto buildNode(Member member, Set<Long> visited, int depthRemaining) {
        if (!visited.add(member.getId())) {
            return new TreeNodeDto(toDto(member), Collections.emptyList(), Collections.emptyList());
        }

        if (depthRemaining == 0) {
            return new TreeNodeDto(toDto(member), getSpouses(member), Collections.emptyList());
        }

        List<TreeNodeDto> children = new ArrayList<>();
        relationRepository.findByParentId(member.getId()).forEach(relation ->
                memberRepository.findById(relation.getChildId())
                        .ifPresent(child -> children.add(buildNode(child, visited, depthRemaining - 1)))
        );

        return new TreeNodeDto(toDto(member), getSpouses(member), children);
    }

    private List<MemberDto> getSpouses(Member member) {
        List<MemberDto> spouses = marriageRepository.findByMember1IdOrMember2Id(member.getId(), member.getId()).stream()
                .map(marriage -> marriage.getMember1Id().equals(member.getId()) ? marriage.getMember2Id() : marriage.getMember1Id())
                .map(memberRepository::findById)
                .filter(java.util.Optional::isPresent)
                .map(java.util.Optional::get)
                .map(this::toDto)
                .toList();
        return spouses;
    }

    private MemberDto toDto(Member member) {
        return new MemberDto(
                member.getId(),
                member.getFullName(),
                member.getGender(),
                member.getDateOfBirth(),
                member.getDateOfDeath(),
                member.getVillage(),
                member.getProfession(),
                member.getPhotoUrl(),
                member.getBio(),
                member.isAliveStatus(),
                member.getGenerationNumber(),
                member.getFatherId(),
                member.getMotherId()
        );
    }
}
