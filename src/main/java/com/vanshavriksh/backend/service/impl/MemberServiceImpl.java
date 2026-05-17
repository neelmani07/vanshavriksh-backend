package com.vanshavriksh.backend.service.impl;

import com.vanshavriksh.backend.dto.MemberDto;
import com.vanshavriksh.backend.dto.PageResponse;
import com.vanshavriksh.backend.entity.Member;
import com.vanshavriksh.backend.entity.Marriage;
import com.vanshavriksh.backend.entity.ParentChildRelation;
import com.vanshavriksh.backend.repository.MarriageRepository;
import com.vanshavriksh.backend.repository.MemberRepository;
import com.vanshavriksh.backend.repository.ParentChildRelationRepository;
import com.vanshavriksh.backend.service.ImageStorageService;
import com.vanshavriksh.backend.service.MemberService;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final MarriageRepository marriageRepository;
    private final ParentChildRelationRepository relationRepository;
    private final ImageStorageService imageStorageService;

    @Override
    public PageResponse<MemberDto> getAllMembers(int page, int size, String sortBy, String direction) {
        Sort sort = Sort.by("desc".equalsIgnoreCase(direction) ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy);
        var result = memberRepository.findAll(PageRequest.of(page, size, sort));
        return new PageResponse<>(
                result.getContent().stream().map(this::toDto).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

    @Override
    public MemberDto getMemberById(Long id) {
        return toDto(memberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Member not found")));
    }

    @Override
    public MemberDto createMember(MemberDto dto) {
        Member member = toEntity(dto, new Member());
        return toDto(memberRepository.save(member));
    }

    @Override
    public MemberDto updateMember(Long id, MemberDto dto) {
        Member existing = memberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Member not found"));
        return toDto(memberRepository.save(toEntity(dto, existing)));
    }

    @Override
    public void deleteMember(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Member not found");
        }
        memberRepository.deleteById(id);
    }

    @Override
    public List<MemberDto> searchByName(String name) {
        return memberRepository.findByFullNameContainingIgnoreCase(name).stream().map(this::toDto).toList();
    }

    @Override
    public MemberDto uploadPhoto(Long memberId, MultipartFile file) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Member not found"));
        if (file.isEmpty()) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "Photo is required");
        }
        member.setPhotoUrl(imageStorageService.storeImage(file, "vanshavriksh/members", "member-" + memberId));
        return toDto(memberRepository.save(member));
    }

    @Override
    @Transactional
    public void mergeMembers(Long sourceMemberId, Long targetMemberId) {
        if (sourceMemberId.equals(targetMemberId)) {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "Source and target cannot be same");
        }
        Member source = memberRepository.findById(sourceMemberId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Source member not found"));
        Member target = memberRepository.findById(targetMemberId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Target member not found"));

        List<Marriage> asMember1 = marriageRepository.findByMember1Id(sourceMemberId);
        List<Marriage> asMember2 = marriageRepository.findByMember2Id(sourceMemberId);
        asMember1.forEach(m -> m.setMember1Id(targetMemberId));
        asMember2.forEach(m -> m.setMember2Id(targetMemberId));
        marriageRepository.saveAll(asMember1);
        marriageRepository.saveAll(asMember2);

        List<ParentChildRelation> asParent = relationRepository.findByParentId(sourceMemberId);
        asParent.forEach(r -> r.setParentId(targetMemberId));
        relationRepository.saveAll(asParent);

        List<ParentChildRelation> asChild = relationRepository.findByChildId(sourceMemberId);
        asChild.forEach(r -> r.setChildId(targetMemberId));
        relationRepository.saveAll(asChild);

        if (target.getBio() == null && source.getBio() != null) {
            target.setBio(source.getBio());
        }
        if (target.getPhotoUrl() == null && source.getPhotoUrl() != null) {
            target.setPhotoUrl(source.getPhotoUrl());
        }
        memberRepository.save(target);

        deduplicateRelations();
        removeSelfMarriages(targetMemberId);
        memberRepository.delete(source);
    }

    private void deduplicateRelations() {
        Set<String> seen = new java.util.HashSet<>();
        relationRepository.findAll().forEach(rel -> {
            String key = rel.getParentId() + ":" + rel.getChildId();
            if (!seen.add(key)) {
                relationRepository.delete(rel);
            }
        });
    }

    private void removeSelfMarriages(Long memberId) {
        marriageRepository.findByMember1IdOrMember2Id(memberId, memberId).forEach(marriage -> {
            if (marriage.getMember1Id().equals(marriage.getMember2Id())) {
                marriageRepository.delete(marriage);
            }
        });
    }

    private Member toEntity(MemberDto dto, Member member) {
        member.setFullName(dto.fullName());
        member.setGender(dto.gender());
        member.setDateOfBirth(dto.dateOfBirth());
        member.setDateOfDeath(dto.dateOfDeath());
        member.setVillage(dto.village());
        member.setProfession(dto.profession());
        member.setPhotoUrl(dto.photoUrl());
        member.setBio(dto.bio());
        member.setAliveStatus(dto.aliveStatus());
        member.setGenerationNumber(dto.generationNumber());
        member.setFatherId(dto.fatherId());
        member.setMotherId(dto.motherId());
        return member;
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
