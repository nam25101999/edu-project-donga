package com.edusys.modules.registration.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.registration.dto.request.CourseRegistrationRequest;
import com.edusys.modules.registration.dto.response.CourseRegistrationResponse;
import com.edusys.modules.registration.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/registrations")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<CourseRegistrationResponse>>> getStudentRegistrations(@PathVariable("studentId") UUID studentId) {
        return ResponseEntity.ok(ApiResponse.success(registrationService.getStudentRegistrations(studentId)));
    }

    @PostMapping
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<ApiResponse<CourseRegistrationResponse>> register(@Valid @RequestBody CourseRegistrationRequest request) {
        return ResponseEntity.ok(ApiResponse.success(registrationService.registerCourse(request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('STUDENT', 'ADMIN')")
    public ResponseEntity<ApiResponse<Void>> cancel(@PathVariable("id") UUID id) {
        registrationService.cancelRegistration(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
