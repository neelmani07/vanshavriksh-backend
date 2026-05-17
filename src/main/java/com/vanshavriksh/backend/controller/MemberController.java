package com.vanshavriksh.backend.controller;

import com.vanshavriksh.backend.dto.MergeMembersRequest;
import com.vanshavriksh.backend.dto.MemberDto;
import com.vanshavriksh.backend.dto.PageResponse;
import com.vanshavriksh.backend.service.MemberService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestPart;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/members")
    public PageResponse<MemberDto> getMembers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return memberService.getAllMembers(page, size, sortBy, direction);
    }

    @GetMapping("/members/{id}")
    public MemberDto getMemberById(@PathVariable Long id) {
        return memberService.getMemberById(id);
    }

    @PostMapping("/members")
    public MemberDto createMember(@RequestBody MemberDto dto) {
        return memberService.createMember(dto);
    }

    @PutMapping("/members/{id}")
    public MemberDto updateMember(@PathVariable Long id, @RequestBody MemberDto dto) {
        return memberService.updateMember(id, dto);
    }

    @DeleteMapping("/members/{id}")
    public void deleteMember(@PathVariable Long id) {
        memberService.deleteMember(id);
    }

    @GetMapping("/search")
    public List<MemberDto> search(@RequestParam String name) {
        return memberService.searchByName(name);
    }

    @PostMapping(value = "/members/{id}/photo", consumes = "multipart/form-data")
    public MemberDto uploadPhoto(@PathVariable Long id, @RequestPart("file") MultipartFile file) {
        return memberService.uploadPhoto(id, file);
    }

    @PostMapping("/members/merge")
    public void mergeMembers(@RequestBody MergeMembersRequest request) {
        memberService.mergeMembers(request.sourceMemberId(), request.targetMemberId());
    }
}
