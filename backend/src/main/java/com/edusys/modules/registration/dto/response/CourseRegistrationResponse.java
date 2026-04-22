package com.edusys.modules.registration.dto.response;

import com.edusys.modules.scheduling.dto.response.CourseSectionResponse;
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
public class CourseRegistrationResponse {
    private UUID id;
    private StudentResponse student;
    private CourseSectionResponse courseSection;
    private RegistrationPeriodResponse registrationPeriod;
    private Integer registrationType;
    private LocalDateTime registeredAt;
    private Integer status;
    private Boolean isPaid;
}
