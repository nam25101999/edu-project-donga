package com.edusys.modules.academic.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.academic.dto.request.TrainingProgramRequest;
import com.edusys.modules.academic.dto.response.TrainingProgramResponse;
import com.edusys.modules.academic.service.TrainingProgramService;
import com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse;
import com.edusys.core.annotation.Loggable;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/training-programs")
@RequiredArgsConstructor
public class TrainingProgramController {

    private final TrainingProgramService trainingProgramService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'GIANGVIEN', 'SINHVIEN')")
    public ResponseEntity<ApiResponse<List<TrainingProgramResponse>>> getAll(@RequestParam(name = "departmentId", required = false) UUID departmentId) {
        if (departmentId != null) {
            return ResponseEntity.ok(ApiResponse.success(trainingProgramService.getByDepartmentId(departmentId)));
        }
        return ResponseEntity.ok(ApiResponse.success(trainingProgramService.getAll()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'GIANGVIEN', 'SINHVIEN')")
    public ResponseEntity<ApiResponse<TrainingProgramResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(trainingProgramService.getById(id)));
    }

    @GetMapping("/major/{majorId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'GIANGVIEN', 'SINHVIEN')")
    public ResponseEntity<ApiResponse<TrainingProgramResponse>> getByMajorId(@PathVariable("majorId") UUID majorId) {
        return ResponseEntity.ok(ApiResponse.success(trainingProgramService.getByMajorId(majorId)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Loggable(value = "Tạo mới Chương trình đào tạo", action = "CREATE", entity = "TRAINING_PROGRAM")
    public ResponseEntity<ApiResponse<TrainingProgramResponse>> create(@Valid @RequestBody TrainingProgramRequest request) {
        return ResponseEntity.ok(ApiResponse.success(trainingProgramService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Loggable(value = "Cập nhật Chương trình đào tạo", action = "UPDATE", entity = "TRAINING_PROGRAM")
    public ResponseEntity<ApiResponse<TrainingProgramResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody TrainingProgramRequest request) {
        return ResponseEntity.ok(ApiResponse.success(trainingProgramService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @Loggable(value = "Xóa Chương trình đào tạo", action = "DELETE", entity = "TRAINING_PROGRAM")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        trainingProgramService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @GetMapping("/{id}/courses")
    @Operation(summary = "Get all courses in a training program", description = "Retrieves all courses mapped to a training program grouped or ordered by semester")
    public ResponseEntity<ApiResponse<List<TrainingProgramCourseResponse>>> getProgramCourses(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(trainingProgramService.getCoursesByProgramId(id)));
    }

    @PostMapping("/{id}/courses")
    @Operation(summary = "Assign a course to a training program")
    @Loggable(value = "Gán môn học vào chương trình", action = "CREATE", entity = "PROGRAM_COURSE")
    public ResponseEntity<ApiResponse<TrainingProgramCourseResponse>> assignCourseToProgram(
            @PathVariable("id") UUID id,
            @Valid @RequestBody com.edusys.modules.academic.dto.request.TrainingProgramCourseRequest request) {
        return ResponseEntity.ok(ApiResponse.success(trainingProgramService.assignCourseToProgram(id, request)));
    }

    @PutMapping("/{id}/courses/{mappingId}")
    @Operation(summary = "Update a course mapping in a training program")
    public ResponseEntity<ApiResponse<TrainingProgramCourseResponse>> updateCourseInProgram(
            @PathVariable("id") UUID id,
            @PathVariable("mappingId") UUID mappingId,
            @Valid @RequestBody com.edusys.modules.academic.dto.request.TrainingProgramCourseRequest request) {
        return ResponseEntity.ok(ApiResponse.success(trainingProgramService.updateCourseInProgram(id, mappingId, request)));
    }

    @DeleteMapping("/{id}/courses/{mappingId}")
    @Operation(summary = "Remove a course from a training program")
    public ResponseEntity<ApiResponse<Void>> removeCourseFromProgram(
            @PathVariable("id") UUID id,
            @PathVariable("mappingId") UUID mappingId) {
        trainingProgramService.removeCourseFromProgram(id, mappingId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
