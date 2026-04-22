package com.edusys.modules.staff.dto.request;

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
public class PositionRequest {

    @NotBlank(message = "Position code is required")
    @Size(max = 100, message = "Position code must not exceed 100 characters")
    private String code;

    @NotBlank(message = "Position name is required")
    @Size(max = 255, message = "Position name must not exceed 255 characters")
    private String name;

    private String description;

    private Boolean isUnique;
}
