package com.edusys.modules.scheduling.dto.response;

import com.edusys.modules.students.dto.response.StudentResponse;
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
public class StudentCourseSectionResponse {
    private UUID id;
    private StudentResponse student;
    private CourseSectionResponse courseSection;
    private String status;
    private LocalDateTime registeredAt;
    private String note;
}
