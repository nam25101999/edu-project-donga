package com.edusys.modules.infrastructure.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponse {
    private UUID id;
    private String code;
    private String name;
    private BuildingResponse building;
    private FloorResponse floor;
    private Integer capacity;
    private String type;
    private String status;
    private Boolean hasProjector;
    private Boolean hasAirConditioner;
    private Boolean hasComputer;
    private String description;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
