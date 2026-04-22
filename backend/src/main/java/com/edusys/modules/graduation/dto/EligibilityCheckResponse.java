package com.edusys.modules.graduation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EligibilityCheckResponse {
    private Boolean isEligible;
    private BigDecimal currentGPA;
    private Integer totalCredits;
    private Integer failedCredits;
    private List<String> missingRequirements;
}
