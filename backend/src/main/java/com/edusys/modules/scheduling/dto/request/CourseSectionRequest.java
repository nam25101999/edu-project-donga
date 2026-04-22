package com.edusys.modules.scheduling.dto.request;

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
public class CourseSectionRequest {

    @NotBlank(message = "Section code is required")
    @Size(max = 100)
    private String code;

    @Size(max = 255)
    private String name;

    private UUID courseId;
    private UUID semesterId;
    private UUID roomId;
    private UUID buildingId;
    
    private Integer maxStudents;
    private Integer minStudents;
    
    private String classType;
    private String status;
    
    private LocalDateTime registrationStart;
    private LocalDateTime registrationEnd;
    
    private String note;
}
