package com.vanshavriksh.backend.repository;

import com.vanshavriksh.backend.entity.Marriage;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarriageRepository extends JpaRepository<Marriage, Long> {
    List<Marriage> findByMember1IdOrMember2Id(Long member1Id, Long member2Id);
    List<Marriage> findByMember1Id(Long member1Id);
    List<Marriage> findByMember2Id(Long member2Id);
}
