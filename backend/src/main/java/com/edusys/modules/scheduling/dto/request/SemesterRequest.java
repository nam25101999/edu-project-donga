package com.edusys.modules.scheduling.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SemesterRequest {

    @NotBlank(message = "Code is required")
    @Size(max = 100)
    private String code;

    @Size(max = 255)
    private String name;

    private UUID schoolYearId;
    private String schoolYearName;
    private LocalDate startDate;
    private LocalDate endDate;
}
