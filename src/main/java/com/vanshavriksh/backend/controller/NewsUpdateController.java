package com.vanshavriksh.backend.controller;

import com.vanshavriksh.backend.dto.NewsUpdateDto;
import com.vanshavriksh.backend.dto.PageResponse;
import com.vanshavriksh.backend.entity.NewsUpdate;
import com.vanshavriksh.backend.repository.NewsUpdateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
public class NewsUpdateController {

    private final NewsUpdateRepository newsUpdateRepository;

    @GetMapping("/updates")
    public PageResponse<NewsUpdateDto> getUpdates(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        var result = newsUpdateRepository.findByActiveStatusTrueOrderByPublishedAtDesc(PageRequest.of(page, size));
        return toPageResponse(result);
    }

    @GetMapping("/admin/updates")
    public PageResponse<NewsUpdateDto> getAdminUpdates(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size
    ) {
        var result = newsUpdateRepository.findAllByOrderByPublishedAtDesc(PageRequest.of(page, size));
        return toPageResponse(result);
    }

    private PageResponse<NewsUpdateDto> toPageResponse(org.springframework.data.domain.Page<NewsUpdate> result) {
        return new PageResponse<>(
                result.getContent().stream().map(this::toDto).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements(),
                result.getTotalPages()
        );
    }

    @GetMapping("/updates/{id}")
    public NewsUpdateDto getUpdate(@PathVariable Long id) {
        return toDto(newsUpdateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Update not found")));
    }

    @PostMapping("/updates")
    public NewsUpdateDto createUpdate(@RequestBody NewsUpdateDto dto) {
        NewsUpdate update = toEntity(dto, new NewsUpdate());
        return toDto(newsUpdateRepository.save(update));
    }

    @PutMapping("/updates/{id}")
    public NewsUpdateDto updateUpdate(@PathVariable Long id, @RequestBody NewsUpdateDto dto) {
        NewsUpdate existing = newsUpdateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Update not found"));
        return toDto(newsUpdateRepository.save(toEntity(dto, existing)));
    }

    @DeleteMapping("/updates/{id}")
    public void deleteUpdate(@PathVariable Long id) {
        if (!newsUpdateRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Update not found");
        }
        newsUpdateRepository.deleteById(id);
    }

    private NewsUpdate toEntity(NewsUpdateDto dto, NewsUpdate update) {
        if (dto.title() == null || dto.title().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Title is required");
        }
        if (dto.summary() == null || dto.summary().trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Brief description is required");
        }
        update.setTitle(dto.title().trim());
        update.setSummary(dto.summary().trim());
        update.setContent(blankToNull(dto.content()));
        update.setActiveStatus(dto.activeStatus());
        if (dto.publishedAt() != null) {
            update.setPublishedAt(dto.publishedAt());
        }
        return update;
    }

    private NewsUpdateDto toDto(NewsUpdate update) {
        return new NewsUpdateDto(
                update.getId(),
                update.getTitle(),
                update.getSummary(),
                update.getContent(),
                update.getPublishedAt(),
                update.isActiveStatus()
        );
    }

    private String blankToNull(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }
}
