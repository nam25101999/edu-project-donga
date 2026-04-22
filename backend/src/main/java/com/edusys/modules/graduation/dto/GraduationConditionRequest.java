package com.edusys.modules.graduation.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GraduationConditionRequest {

    @NotNull(message = "Training program is required")
    private UUID trainingProgramId;

    private String appliedCohort;
    private Integer minTotalCredits;
    private BigDecimal minGPA;
    private Integer maxFailedCredits;
    private String englishRequirement;
    private String itRequirement;
    private String conductRequired;
    private String note;
}
