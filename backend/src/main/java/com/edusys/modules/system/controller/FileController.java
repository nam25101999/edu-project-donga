package com.edusys.modules.system.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.system.service.FileStorageService;
import com.edusys.modules.users.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {

    private final FileStorageService fileStorageService;
    private final UserService userService;

    @PostMapping("/upload/avatar")
    public ResponseEntity<ApiResponse<Map<String, String>>> uploadAvatar(@RequestParam("file") MultipartFile file) {
        // Validate file type
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new RuntimeException("Invalid file type. Only images are allowed.");
        }

        // Store file
        String filePath = fileStorageService.storeFile(file, "avatars");
        String fileUrl = "/uploads/" + filePath;

        return ResponseEntity.ok(ApiResponse.success(Map.of("url", fileUrl)));
    }
}
