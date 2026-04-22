package com.edusys.modules.infrastructure.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomRequest {

    @NotBlank(message = "Room code is required")
    @Size(max = 100)
    private String code;

    @Size(max = 255)
    private String name;

    private UUID buildingId;
    private UUID floorId;
    
    private Integer capacity;
    private String type;
    private String status;
    
    private Boolean hasProjector;
    private Boolean hasAirConditioner;
    private Boolean hasComputer;
    
    private String description;
}
