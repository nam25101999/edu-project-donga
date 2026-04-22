package com.edusys.modules.graduation.dto;

import com.edusys.modules.academic.dto.response.TrainingProgramResponse;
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
public class GraduationConditionResponse {
    private UUID id;
    private TrainingProgramResponse trainingProgram;
    private String appliedCohort;
    private Integer minTotalCredits;
    private BigDecimal minGPA;
    private Integer maxFailedCredits;
    private String englishRequirement;
    private String itRequirement;
    private String conductRequired;
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
