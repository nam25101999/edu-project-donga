package com.edusys.modules.exams.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamRegistrationRequest {

    @NotNull(message = "Exam is required")
    private UUID examId;

    @NotNull(message = "Exam room is required")
    private UUID examRoomId;

    @NotNull(message = "Student is required")
    private UUID studentId;

    private String rollNumber;
}
