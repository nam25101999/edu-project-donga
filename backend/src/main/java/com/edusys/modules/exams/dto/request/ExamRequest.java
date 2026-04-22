package com.edusys.modules.exams.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamRequest {

    @NotNull(message = "Exam type is required")
    private UUID examTypeId;

    @NotNull(message = "Course section is required")
    private UUID courseSectionId;

    @NotNull(message = "Semester is required")
    private UUID semesterId;

    private LocalDate examDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer durationMinutes;
    private String examFormat;
    private String examStatus;
    private Integer supervisorCount;
}
