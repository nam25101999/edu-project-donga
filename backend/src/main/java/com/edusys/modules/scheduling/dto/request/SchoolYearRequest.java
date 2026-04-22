package com.edusys.modules.scheduling.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SchoolYearRequest {

    @NotBlank(message = "Code is required")
    @Size(max = 100)
    private String code;

    @Size(max = 255)
    private String name;

    private String description;
    private String note;
    private LocalDate startDate;
    private LocalDate endDate;
}
