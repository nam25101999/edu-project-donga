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
public class TrainingProgramRequest {

    @NotBlank(message = "Program code is required")
    @Size(max = 100, message = "Program code must not exceed 100 characters")
    private String code;

    @NotBlank(message = "Program name is required")
    @Size(max = 255, message = "Program name must not exceed 255 characters")
    private String name;

    private String nameEn;
    
    private UUID majorId;
    
    private UUID academicYearId;
    
    private Integer totalCredits;
    
    private Double durationYears;
    
    private String degree;
    
    private String description;
}
