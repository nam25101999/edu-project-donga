package com.edusys.modules.exams.dto.response;

import com.edusys.modules.staff.dto.response.EmployeeResponse;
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
public class ExamResultResponse {
    private UUID id;
    private ExamRegistrationResponse registration;
    private BigDecimal score;
    private String status;
    private EmployeeResponse grader;
    private LocalDateTime gradedAt;
    private Boolean isLocked;
    private String appealStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
