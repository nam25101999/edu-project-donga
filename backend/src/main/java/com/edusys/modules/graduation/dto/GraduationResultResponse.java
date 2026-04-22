package com.edusys.modules.graduation.dto;

import com.edusys.modules.staff.dto.response.EmployeeResponse;
import com.edusys.modules.students.dto.response.StudentResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GraduationResultResponse {
    private UUID id;
    private StudentResponse student;
    private GraduationConditionResponse graduationCondition;
    private BigDecimal gpa;
    private Integer totalCredits;
    private Integer failedCredits;
    private Integer result;
    private Integer classification;
    private LocalDate decisionDate;
    private EmployeeResponse reviewer;
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
