package com.edusys.modules.grading.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GradeScaleRequest {

    @NotBlank(message = "Scale code is required")
    @Size(max = 10)
    private String scaleCode;

    @NotNull(message = "Min score is required")
    private BigDecimal minScore;

    @NotNull(message = "Max score is required")
    private BigDecimal maxScore;

    @NotBlank(message = "Letter grade is required")
    @Size(max = 2)
    private String letterGrade;

    @NotNull(message = "GPA value is required")
    private BigDecimal gpaValue;

    private Boolean isPass;
}
