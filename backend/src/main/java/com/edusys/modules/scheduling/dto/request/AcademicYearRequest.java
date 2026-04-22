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
public class AcademicYearRequest {

    @NotBlank(message = "Code is required")
    @Size(max = 50)
    private String code;

    @Size(max = 100)
    private String name;

    @Size(max = 20)
    private String year;

    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
}
