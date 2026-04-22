package com.edusys.modules.grading.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class GradeComponentRequest {

    private UUID courseSectionId;

    @NotBlank(message = "Component code is required")
    @Size(max = 20)
    private String componentCode;

    @Size(max = 50)
    private String componentName;

    @NotNull(message = "Weight percentage is required")
    private BigDecimal weightPercentage;

    private BigDecimal minScore;
    private BigDecimal maxScore;
    private Boolean isRequired;
    private Integer inputOrder;
}
