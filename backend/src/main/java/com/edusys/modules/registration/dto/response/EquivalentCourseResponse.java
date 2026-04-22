package com.edusys.modules.registration.dto.response;

import com.edusys.modules.academic.dto.response.CourseResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquivalentCourseResponse {
    private UUID id;
    private CourseResponse originalCourse;
    private CourseResponse equivalentCourse;
    private Integer equivalenceType;
    private LocalDate effectDate;
    private String note;
}
