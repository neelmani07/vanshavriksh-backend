package com.vanshavriksh.backend.controller;

import com.vanshavriksh.backend.dto.GalleryImageDto;
import com.vanshavriksh.backend.dto.PageResponse;
import com.vanshavriksh.backend.entity.GalleryImage;
import com.vanshavriksh.backend.repository.GalleryImageRepository;
import com.vanshavriksh.backend.service.ImageStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
public class GalleryImageController {

    private final GalleryImageRepository galleryImageRepository;
    private final ImageStorageService imageStorageService;

    @GetMapping("/gallery/images")
    public PageResponse<GalleryImageDto> getImages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "24") int size
    ) {
        var result = galleryImageRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, size));
        return new PageResponse<>(
                result.getContent().stream().map(this::toDto).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

    @PostMapping(value = "/gallery/images", consumes = "multipart/form-data")
    public GalleryImageDto uploadImage(
            @RequestPart("file") MultipartFile file,
            @RequestParam String title,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String uploadedBy
    ) {
        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Image is required");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title is required");
        }

        GalleryImage image = new GalleryImage();
        image.setTitle(title.trim());
        image.setDescription(blankToNull(description));
        image.setUploadedBy(blankToNull(uploadedBy));
        image.setImageUrl(imageStorageService.storeImage(file, "vanshavriksh/gallery", "gallery"));
        return toDto(galleryImageRepository.save(image));
    }

    private GalleryImageDto toDto(GalleryImage image) {
        return new GalleryImageDto(
                image.getId(),
                image.getTitle(),
                image.getDescription(),
                image.getImageUrl(),
                image.getUploadedBy(),
                image.getCreatedAt()
        );
    }

    private String blankToNull(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }
}
