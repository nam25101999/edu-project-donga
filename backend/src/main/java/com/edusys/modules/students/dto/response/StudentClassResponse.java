package com.edusys.modules.students.dto.response;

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
public class StudentClassResponse {
    private UUID id;
    private String code;
    private String name;
    private com.edusys.modules.scheduling.dto.response.AcademicYearResponse academicYear;
    private com.edusys.modules.staff.dto.response.DepartmentResponse department;
    private com.edusys.modules.academic.dto.response.MajorResponse major;
    private com.edusys.modules.academic.dto.response.TrainingProgramResponse trainingProgram;
    private com.edusys.modules.staff.dto.response.EmployeeResponse advisor;
    private String advisorName;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
