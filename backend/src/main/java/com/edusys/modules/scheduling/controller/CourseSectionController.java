package com.edusys.modules.scheduling.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.scheduling.dto.request.CourseSectionRequest;
import com.edusys.modules.scheduling.dto.response.CourseSectionResponse;
import com.edusys.modules.scheduling.service.CourseSectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/course-sections")
@RequiredArgsConstructor
public class CourseSectionController {

    private final CourseSectionService courseSectionService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<List<CourseSectionResponse>>> getAll(@RequestParam(name = "departmentId", required = false) UUID departmentId) {
        if (departmentId != null) {
            return ResponseEntity.ok(ApiResponse.success(courseSectionService.getByDepartmentId(departmentId)));
        }
        return ResponseEntity.ok(ApiResponse.success(courseSectionService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<CourseSectionResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(courseSectionService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<CourseSectionResponse>> create(@Valid @RequestBody CourseSectionRequest request) {
        return ResponseEntity.ok(ApiResponse.success(courseSectionService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<CourseSectionResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody CourseSectionRequest request) {
        return ResponseEntity.ok(ApiResponse.success(courseSectionService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        courseSectionService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
