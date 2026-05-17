package com.vanshavriksh.backend.repository;

import com.vanshavriksh.backend.entity.NewsUpdate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsUpdateRepository extends JpaRepository<NewsUpdate, Long> {
    Page<NewsUpdate> findByActiveStatusTrueOrderByPublishedAtDesc(Pageable pageable);

    Page<NewsUpdate> findAllByOrderByPublishedAtDesc(Pageable pageable);
}
