package com.edusys.modules.academic.dto.response;

import com.edusys.modules.staff.dto.response.DepartmentResponse;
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
public class CourseResponse {
    private UUID id;
    private String code;
    private String name;
    private String nameEn;
    private Integer credits;
    private Integer theoryHours;
    private Integer practiceHours;
    private Integer selfStudyHours;
    private DepartmentResponse department;
    private String description;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
