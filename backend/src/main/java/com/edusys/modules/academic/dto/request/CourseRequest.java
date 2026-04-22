package com.edusys.modules.academic.dto.request;

import jakarta.validation.constraints.Min;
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
public class CourseRequest {

    @NotBlank(message = "Course code is required")
    @Size(max = 100, message = "Course code must not exceed 100 characters")
    private String code;

    @NotBlank(message = "Course name is required")
    @Size(max = 255, message = "Course name must not exceed 255 characters")
    private String name;

    private String nameEn;

    @Min(value = 0, message = "Credits cannot be negative")
    private Integer credits;

    private Integer theoryHours;
    private Integer practiceHours;
    private Integer selfStudyHours;
    
    private UUID departmentId;
    
    private String description;
}
