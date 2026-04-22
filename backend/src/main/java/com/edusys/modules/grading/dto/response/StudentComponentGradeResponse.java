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
public class StudentComponentGradeResponse {
    private UUID id;
    private CourseRegistrationResponse registration;
    private GradeComponentResponse gradeComponent;
    private BigDecimal score;
    private Boolean isRetake;
    private Boolean isLocked;
    private String note;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
