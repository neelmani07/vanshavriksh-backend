package com.vanshavriksh.backend.repository;

import com.vanshavriksh.backend.entity.GalleryImage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GalleryImageRepository extends JpaRepository<GalleryImage, Long> {
    Page<GalleryImage> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
