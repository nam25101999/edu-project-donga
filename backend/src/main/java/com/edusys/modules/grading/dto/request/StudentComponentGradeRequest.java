package com.edusys.modules.grading.dto.request;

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
public class StudentComponentGradeRequest {

    @NotNull(message = "Registration ID is required")
    private UUID registrationId;

    @NotNull(message = "Grade component ID is required")
    private UUID gradeComponentId;

    @NotNull(message = "Score is required")
    private BigDecimal score;

    private Boolean isRetake;
    private Boolean isLocked;
    private String note;
}
