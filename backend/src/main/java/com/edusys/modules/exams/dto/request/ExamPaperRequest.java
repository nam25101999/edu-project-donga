package com.edusys.modules.exams.dto.request;

import jakarta.validation.constraints.NotBlank;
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
public class ExamPaperRequest {

    @NotNull(message = "Exam is required")
    private UUID examId;

    @NotBlank(message = "Paper code is required")
    private String paperCode;

    private String fileUrl;
}
