package com.vanshavriksh.backend.repository;

import com.vanshavriksh.backend.entity.ParentChildRelation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParentChildRelationRepository extends JpaRepository<ParentChildRelation, Long> {
    List<ParentChildRelation> findByParentId(Long parentId);
    List<ParentChildRelation> findByChildId(Long childId);
}
