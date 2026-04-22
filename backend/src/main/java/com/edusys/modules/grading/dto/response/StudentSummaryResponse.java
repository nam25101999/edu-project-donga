package com.edusys.modules.grading.dto.response;

import com.edusys.modules.registration.dto.response.CourseRegistrationResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentSummaryResponse {
    private UUID id;
    private CourseRegistrationResponse registration;
    private BigDecimal totalScore;
    private GradeScaleResponse gradeScale;
    private String letterGrade;
    private BigDecimal gpaValue;
    private String result;
    private Boolean isFinalized;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
