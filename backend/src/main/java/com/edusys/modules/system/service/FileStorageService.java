package com.edusys.modules.system.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {
    String storeFile(MultipartFile file, String subDir);
    void deleteFile(String fileName);
}
