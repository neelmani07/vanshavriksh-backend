package com.vanshavriksh.backend.service;

import com.vanshavriksh.backend.dto.MemberDto;
import com.vanshavriksh.backend.dto.PageResponse;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface MemberService {
    PageResponse<MemberDto> getAllMembers(int page, int size, String sortBy, String direction);
    MemberDto getMemberById(Long id);
    MemberDto createMember(MemberDto dto);
    MemberDto updateMember(Long id, MemberDto dto);
    void deleteMember(Long id);
    List<MemberDto> searchByName(String name);
    MemberDto uploadPhoto(Long memberId, MultipartFile file);
    void mergeMembers(Long sourceMemberId, Long targetMemberId);
}
