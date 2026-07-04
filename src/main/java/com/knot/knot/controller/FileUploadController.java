package com.knot.knot.controller;

import com.knot.knot.dto.FileUploadResponse;
import com.knot.knot.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileUploadController {

    @Autowired
    private FileStorageService fileStorageService;

    @PostMapping("/poster")
    public FileUploadResponse uploadPoster(
            @RequestParam("file") MultipartFile file) {

        String fileName = fileStorageService.uploadPoster(file);

        return new FileUploadResponse(
                fileName,
                "http://localhost:8081/uploads/posters/" + fileName,
                "Poster uploaded successfully"
        );
    }

    @PostMapping("/logo")
    public FileUploadResponse uploadLogo(
            @RequestParam("file") MultipartFile file) {

        String fileName = fileStorageService.uploadLogo(file);

        return new FileUploadResponse(
                fileName,
                "http://localhost:8081/uploads/logos/" + fileName,
                "Logo uploaded successfully"
        );
    }

    @PostMapping("/profile")
    public FileUploadResponse uploadProfile(
            @RequestParam("file") MultipartFile file) {

        String fileName = fileStorageService.uploadProfile(file);

        return new FileUploadResponse(
                fileName,
                "http://localhost:8081/uploads/profiles/" + fileName,
                "Profile uploaded successfully"
        );
    }
}