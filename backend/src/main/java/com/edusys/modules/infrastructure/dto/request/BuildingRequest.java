package com.edusys.modules.infrastructure.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BuildingRequest {

    @NotBlank(message = "Building code is required")
    @Size(max = 100)
    private String code;

    @Size(max = 255)
    private String name;

    private String address;
    private Integer totalFloors;
    private String buildingType;
    private String description;
    private String note;
}
