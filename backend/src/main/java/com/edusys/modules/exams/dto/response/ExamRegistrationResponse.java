package com.edusys.modules.exams.dto.response;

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
public class ExamRegistrationResponse {
    private UUID id;
    private ExamResponse exam;
    private ExamRoomResponse examRoom;
    private StudentResponse student;
    private String rollNumber;
    private LocalDateTime createdAt;
}
