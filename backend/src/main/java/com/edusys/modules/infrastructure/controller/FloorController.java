package com.edusys.modules.infrastructure.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.infrastructure.dto.request.FloorRequest;
import com.edusys.modules.infrastructure.dto.response.FloorResponse;
import com.edusys.modules.infrastructure.service.FloorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/floors")
@RequiredArgsConstructor
public class FloorController {

    private final FloorService floorService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<FloorResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(floorService.getAll()));
    }

    @GetMapping("/building/{buildingId}")
    public ResponseEntity<ApiResponse<List<FloorResponse>>> getByBuilding(@PathVariable("buildingId") UUID buildingId) {
        return ResponseEntity.ok(ApiResponse.success(floorService.getByBuilding(buildingId)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FloorResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(floorService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<FloorResponse>> create(@Valid @RequestBody FloorRequest request) {
        return ResponseEntity.ok(ApiResponse.success(floorService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<FloorResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody FloorRequest request) {
        return ResponseEntity.ok(ApiResponse.success(floorService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        floorService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
