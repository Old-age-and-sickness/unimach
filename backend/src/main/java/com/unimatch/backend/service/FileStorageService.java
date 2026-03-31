package com.unimatch.backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileStorageService {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    public String saveProfileImage(MultipartFile file) throws IOException {

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        Path rootPath = Paths.get(System.getProperty("user.dir"));
        Path profileDir = rootPath.resolve(uploadDir).resolve("profiles");

        Files.createDirectories(profileDir);

        Path destination = profileDir.resolve(fileName);
        file.transferTo(destination.toFile());

        return "/uploads/profiles/" + fileName;
    }
}