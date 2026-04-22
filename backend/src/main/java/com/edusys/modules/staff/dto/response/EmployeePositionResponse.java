package com.edusys.modules.staff.dto.response;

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
public class EmployeePositionResponse {
    private UUID id;
    private PositionResponse position;
    private String description;
    private String note;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String majorsNote;
    private String trainingProgramsNote;
    private String coursesNote;
    private String trainingProgramCoursesNote;
}
