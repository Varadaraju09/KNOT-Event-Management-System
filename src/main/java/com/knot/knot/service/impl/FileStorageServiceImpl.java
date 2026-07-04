package com.knot.knot.service.impl;

import com.knot.knot.service.FileStorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final String POSTER_PATH = "uploads/posters/";
    private final String LOGO_PATH = "uploads/logos/";
    private final String PROFILE_PATH = "uploads/profiles/";

    @Override
    public String uploadPoster(MultipartFile file) {
        return saveFile(file, POSTER_PATH);
    }

    @Override
    public String uploadLogo(MultipartFile file) {
        return saveFile(file, LOGO_PATH);
    }

    @Override
    public String uploadProfile(MultipartFile file) {
        return saveFile(file, PROFILE_PATH);
    }

    private String saveFile(MultipartFile file, String uploadDir) {

        try {

            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = file.getOriginalFilename();

            Path filePath = uploadPath.resolve(fileName);

            Files.copy(file.getInputStream(),
                    filePath,
                    StandardCopyOption.REPLACE_EXISTING);

            return fileName;

        } catch (IOException e) {
            throw new RuntimeException("Could not store file.", e);
        }
    }
}