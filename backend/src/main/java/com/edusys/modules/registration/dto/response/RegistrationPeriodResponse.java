package com.edusys.modules.registration.dto.response;

import com.edusys.modules.scheduling.dto.response.SemesterResponse;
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
public class RegistrationPeriodResponse {
    private UUID id;
    private String name;
    private SemesterResponse semester;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String targetConfig;
    private Integer maxCredits;
    private Integer minCredits;
    private Boolean allowRetake;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
