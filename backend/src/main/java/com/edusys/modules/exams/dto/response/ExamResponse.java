package com.edusys.modules.exams.dto.response;

import com.edusys.modules.scheduling.dto.response.CourseSectionResponse;
import com.edusys.modules.scheduling.dto.response.SemesterResponse;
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
public class ExamResponse {
    private UUID id;
    private ExamTypeResponse examType;
    private CourseSectionResponse courseSection;
    private SemesterResponse semester;
    private LocalDate examDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer durationMinutes;
    private String examFormat;
    private String examStatus;
    private Integer supervisorCount;
}
