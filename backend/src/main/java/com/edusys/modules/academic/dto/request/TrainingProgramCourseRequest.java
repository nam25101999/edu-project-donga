package com.edusys.modules.academic.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class TrainingProgramCourseRequest {

    @NotNull(message = "Course ID cannot be null")
    private UUID courseId;

    @NotNull(message = "Semester cannot be null")
    private Integer semester;

    private Boolean isRequired;

    private String note;
}
