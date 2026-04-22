package com.edusys.modules.graduation.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GraduationResultRequest {

    @NotNull(message = "Student is required")
    private UUID studentId;

    @NotNull(message = "Condition ID is required")
    private UUID conditionId;

    private BigDecimal gpa;
    private Integer totalCredits;
    private Integer failedCredits;
    private Integer result;
    private Integer classification;
    private LocalDate decisionDate;
    private UUID reviewerId;
    private String note;
}
