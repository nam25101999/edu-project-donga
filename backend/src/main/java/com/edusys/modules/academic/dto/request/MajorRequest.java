package com.edusys.modules.academic.dto.request;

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
public class MajorRequest {

    @NotBlank(message = "Major code is required")
    @Size(max = 100, message = "Major code must not exceed 100 characters")
    private String code;

    @NotBlank(message = "Major name is required")
    @Size(max = 255, message = "Major name must not exceed 255 characters")
    private String name;

    private String nameEn;
    private String description;
    
    private UUID departmentId;
}
