package com.edusys.modules.registration.dto.request;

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
public class CourseRegistrationRequest {

    private UUID studentId;
    private UUID courseSectionId;
    private UUID registrationPeriodId;
    
    private Integer registrationType; // e.g., NEW, RETAKE, IMPROVE
    private LocalDateTime registeredAt; // populated by service
    private Integer status; // populated by service
    private Boolean isPaid; // defaulted
}
