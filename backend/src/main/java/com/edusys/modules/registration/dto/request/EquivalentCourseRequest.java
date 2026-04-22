package com.edusys.modules.registration.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EquivalentCourseRequest {
    private UUID originalCourseId;
    private UUID equivalentCourseId;
    private Integer equivalenceType;
    private LocalDate effectDate;
    private String note;
}
