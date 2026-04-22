package com.edusys.modules.academic.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainingProgramResponse {
    private UUID id;
    private String code;
    private String name;
    private String nameEn;
    private MajorResponse major;
    private UUID academicYearId;
    private Integer totalCredits;
    private Double durationYears;
    private String degree;
    private String description;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
