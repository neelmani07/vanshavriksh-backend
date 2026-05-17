package com.vanshavriksh.backend.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.vanshavriksh.backend.config.CloudinaryProperties;
import com.vanshavriksh.backend.service.ImageStorageService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ImageStorageServiceImpl implements ImageStorageService {

    private final Cloudinary cloudinary;
    private final CloudinaryProperties cloudinaryProperties;

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    @Override
    public String storeImage(MultipartFile file, String folder, String filenamePrefix) {
        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Image is required");
        }

        if (cloudinaryProperties.enabled()) {
            return storeInCloudinary(file, folder, filenamePrefix);
        }
        return storeLocally(file, filenamePrefix);
    }

    private String storeInCloudinary(MultipartFile file, String folder, String filenamePrefix) {
        try {
            Map<?, ?> result = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap(
                    "folder", folder,
                    "public_id", filenamePrefix + "-" + UUID.randomUUID(),
                    "resource_type", "image"
            ));
            Object secureUrl = result.get("secure_url");
            if (secureUrl == null) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Cloudinary upload did not return a URL");
            }
            return secureUrl.toString();
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unable to upload image");
        }
    }

    private String storeLocally(MultipartFile file, String filenamePrefix) {
        String original = file.getOriginalFilename() == null ? "image.jpg" : file.getOriginalFilename();
        String extension = original.contains(".") ? original.substring(original.lastIndexOf('.')) : ".jpg";
        String filename = filenamePrefix + "-" + UUID.randomUUID() + extension;
        try {
            Path baseDir = Path.of(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(baseDir);
            Files.copy(file.getInputStream(), baseDir.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Unable to store image");
        }
        return "/uploads/" + filename;
    }
}
