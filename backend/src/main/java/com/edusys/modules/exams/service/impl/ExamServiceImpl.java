package com.edusys.modules.exams.service.impl;

import com.edusys.modules.scheduling.entity.CourseSection;
import com.edusys.modules.scheduling.repository.CourseSectionRepository;
import com.edusys.modules.exams.dto.request.ExamRequest;
import com.edusys.modules.exams.dto.request.ExamRoomRequest;
import com.edusys.modules.exams.dto.response.ExamResponse;
import com.edusys.modules.exams.dto.response.ExamRoomResponse;
import com.edusys.modules.exams.entity.Exam;
import com.edusys.modules.exams.entity.ExamRoom;
import com.edusys.modules.exams.entity.ExamType;
import com.edusys.modules.exams.mapper.ExamMapper;
import com.edusys.modules.exams.mapper.ExamRoomMapper;
import com.edusys.modules.exams.repository.ExamRepository;
import com.edusys.modules.exams.repository.ExamRoomRepository;
import com.edusys.modules.exams.repository.ExamTypeRepository;
import com.edusys.modules.exams.service.ExamService;
import com.edusys.modules.infrastructure.entity.Room;
import com.edusys.modules.infrastructure.repository.RoomRepository;
import com.edusys.modules.scheduling.entity.Semester;
import com.edusys.modules.scheduling.repository.SemesterRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final ExamRoomRepository examRoomRepository;
    private final ExamTypeRepository examTypeRepository;
    private final CourseSectionRepository courseSectionRepository;
    private final SemesterRepository semesterRepository;
    private final RoomRepository roomRepository;
    private final ExamMapper examMapper;
    private final ExamRoomMapper examRoomMapper;

    @Override
    @Transactional
    public ExamResponse createExam(ExamRequest request) {
        ExamType type = examTypeRepository.findById(request.getExamTypeId())
                .orElseThrow(() -> new EntityNotFoundException("Exam Type not found"));
        CourseSection section = courseSectionRepository.findById(request.getCourseSectionId())
                .orElseThrow(() -> new EntityNotFoundException("Course Section not found"));
        Semester semester = semesterRepository.findById(request.getSemesterId())
                .orElseThrow(() -> new EntityNotFoundException("Semester not found"));

        Exam entity = examMapper.toEntity(request);
        entity.setExamType(type);
        entity.setCourseSection(section);
        entity.setSemester(semester);

        return examMapper.toResponse(examRepository.save(entity));
    }

    @Override
    public List<ExamResponse> getExamsBySemester(UUID semesterId) {
        return examRepository.findBySemesterId(semesterId).stream()
                .map(examMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ExamRoomResponse assignRoom(ExamRoomRequest request) {
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new EntityNotFoundException("Exam not found"));
        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new EntityNotFoundException("Room not found"));

        ExamRoom entity = ExamRoom.builder()
                .exam(exam)
                .room(room)
                .capacity(request.getCapacity())
                .build();

        return examRoomMapper.toResponse(examRoomRepository.save(entity));
    }

    @Override
    public List<ExamRoomResponse> getRoomsByExam(UUID examId) {
        return examRoomRepository.findByExamId(examId).stream()
                .map(examRoomMapper::toResponse)
                .collect(Collectors.toList());
    }
}
