package com.edusys.modules.academic.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainingProgramCourseResponse {
    private UUID id;
    private UUID courseId;
    private String courseCode;
    private String courseName;
    private Integer credits;
    private Integer semester;
    private Boolean isRequired;
    private String note;
}
