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
public class MajorResponse {
    private UUID id;
    private String code;
    private String name;
    private String nameEn;
    private String description;
    private DepartmentResponse department;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private java.util.List<com.edusys.modules.students.dto.response.StudentClassResponse> classes;
}
