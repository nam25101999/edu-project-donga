package com.edusys.modules.exams.dto.response;

import com.edusys.modules.infrastructure.dto.response.RoomResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamRoomResponse {
    private UUID id;
    private ExamResponse exam;
    private RoomResponse room;
    private Integer capacity;
}
