package com.edusys.modules.registration.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.registration.dto.request.RegistrationPeriodRequest;
import com.edusys.modules.registration.dto.response.RegistrationPeriodResponse;
import com.edusys.modules.registration.service.RegistrationPeriodService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/registration-periods")
@RequiredArgsConstructor
public class RegistrationPeriodController {

    private final RegistrationPeriodService registrationPeriodService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<RegistrationPeriodResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(registrationPeriodService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RegistrationPeriodResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(registrationPeriodService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<RegistrationPeriodResponse>> create(@Valid @RequestBody RegistrationPeriodRequest request) {
        return ResponseEntity.ok(ApiResponse.success(registrationPeriodService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<RegistrationPeriodResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody RegistrationPeriodRequest request) {
        return ResponseEntity.ok(ApiResponse.success(registrationPeriodService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        registrationPeriodService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
