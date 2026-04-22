package com.edusys.modules.registration.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
public class RegistrationPeriodRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 200)
    private String name;

    private UUID semesterId;
    
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    
    private String targetConfig;
    
    private Integer maxCredits;
    private Integer minCredits;
    
    private Boolean allowRetake;
}
