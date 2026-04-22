package com.edusys.modules.grading.dto.response;

import com.edusys.modules.scheduling.dto.response.CourseSectionResponse;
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
public class GradeComponentResponse {
    private UUID id;
    private CourseSectionResponse courseSection;
    private String componentCode;
    private String componentName;
    private BigDecimal weightPercentage;
    private BigDecimal minScore;
    private BigDecimal maxScore;
    private Boolean isRequired;
    private Integer inputOrder;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
