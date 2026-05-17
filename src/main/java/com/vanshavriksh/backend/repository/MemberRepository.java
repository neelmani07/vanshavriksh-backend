package com.vanshavriksh.backend.repository;

import com.vanshavriksh.backend.entity.Member;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByFullNameContainingIgnoreCase(String fullName);
}
