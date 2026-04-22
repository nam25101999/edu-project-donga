package com.edusys.modules.system.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.system.dto.SystemSettingRequest;
import com.edusys.modules.system.dto.SystemSettingResponse;
import com.edusys.modules.system.service.SystemSettingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/system-settings")
@RequiredArgsConstructor
public class SystemSettingController {

    private final SystemSettingService systemSettingService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SystemSettingResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(systemSettingService.getAll()));
    }

    @GetMapping("/{key}")
    public ResponseEntity<ApiResponse<SystemSettingResponse>> getByKey(@PathVariable("key") String key) {
        return ResponseEntity.ok(ApiResponse.success(systemSettingService.getByKey(key)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SystemSettingResponse>> create(@Valid @RequestBody SystemSettingRequest request) {
        return ResponseEntity.ok(ApiResponse.success(systemSettingService.create(request)));
    }

    @PatchMapping("/{key}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SystemSettingResponse>> update(@PathVariable("key") String key, @RequestParam String value) {
        return ResponseEntity.ok(ApiResponse.success(systemSettingService.update(key, value)));
    }
}
