package com.edusys.modules.exams.service;

import com.edusys.modules.exams.dto.request.ExamRequest;
import com.edusys.modules.exams.dto.request.ExamRoomRequest;
import com.edusys.modules.exams.dto.response.ExamResponse;
import com.edusys.modules.exams.dto.response.ExamRoomResponse;

import java.util.List;
import java.util.UUID;

public interface ExamService {
    ExamResponse createExam(ExamRequest request);
    List<ExamResponse> getExamsBySemester(UUID semesterId);
    ExamRoomResponse assignRoom(ExamRoomRequest request);
    List<ExamRoomResponse> getRoomsByExam(UUID examId);
}
