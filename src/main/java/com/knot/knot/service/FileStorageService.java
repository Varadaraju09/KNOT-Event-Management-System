package com.knot.knot.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    String uploadPoster(MultipartFile file);

    String uploadLogo(MultipartFile file);

    String uploadProfile(MultipartFile file);

}