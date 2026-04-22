package com.edusys.modules.infrastructure.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.infrastructure.dto.request.RoomRequest;
import com.edusys.modules.infrastructure.dto.response.RoomResponse;
import com.edusys.modules.infrastructure.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(roomService.getAll()));
    }

    @GetMapping("/building/{buildingId}")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getByBuilding(@PathVariable("buildingId") UUID buildingId) {
        return ResponseEntity.ok(ApiResponse.success(roomService.getByBuilding(buildingId)));
    }

    @GetMapping("/floor/{floorId}")
    public ResponseEntity<ApiResponse<List<RoomResponse>>> getByFloor(@PathVariable("floorId") UUID floorId) {
        return ResponseEntity.ok(ApiResponse.success(roomService.getByFloor(floorId)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoomResponse>> getById(@PathVariable("id") UUID id) {
        return ResponseEntity.ok(ApiResponse.success(roomService.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<RoomResponse>> create(@Valid @RequestBody RoomRequest request) {
        return ResponseEntity.ok(ApiResponse.success(roomService.create(request)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GIAOVU')")
    public ResponseEntity<ApiResponse<RoomResponse>> update(@PathVariable("id") UUID id, @Valid @RequestBody RoomRequest request) {
        return ResponseEntity.ok(ApiResponse.success(roomService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable("id") UUID id) {
        roomService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
