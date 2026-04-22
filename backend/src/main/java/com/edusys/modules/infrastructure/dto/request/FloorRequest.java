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
public class FloorRequest {

    @Size(max = 100)
    private String code;

    @Size(max = 255)
    private String name;

    private Integer floorNumber;
    private UUID buildingId;
    private String description;
}
