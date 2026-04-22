package com.edusys.modules.academic.service.impl;

import com.edusys.modules.academic.dto.request.TrainingProgramRequest;
import com.edusys.modules.academic.dto.response.TrainingProgramResponse;
import com.edusys.modules.academic.entity.Major;
import com.edusys.modules.academic.entity.TrainingProgram;
import com.edusys.modules.academic.mapper.TrainingProgramMapper;
import com.edusys.modules.academic.repository.MajorRepository;
import com.edusys.modules.academic.repository.TrainingProgramRepository;
import com.edusys.modules.academic.service.TrainingProgramService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TrainingProgramServiceImpl implements TrainingProgramService {

    private final TrainingProgramRepository trainingProgramRepository;
    private final MajorRepository majorRepository;
    private final TrainingProgramMapper trainingProgramMapper;
    private final com.edusys.modules.academic.repository.TrainingProgramCourseRepository trainingProgramCourseRepository;
    private final com.edusys.modules.academic.repository.CourseRepository courseRepository;

    @Override
    public List<TrainingProgramResponse> getAll() {
        return trainingProgramRepository.findAll().stream()
                .map(trainingProgramMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TrainingProgramResponse> getByDepartmentId(UUID departmentId) {
        return trainingProgramRepository.findByMajorDepartmentId(departmentId).stream()
                .map(trainingProgramMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TrainingProgramResponse getById(UUID id) {
        return trainingProgramRepository.findById(id)
                .map(trainingProgramMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Training Program not found with id: " + id));
    }

    @Override
    public TrainingProgramResponse getByCode(String code) {
        return trainingProgramRepository.findByCode(code)
                .map(trainingProgramMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Training Program not found with code: " + code));
    }

    @Override
    @Transactional
    public TrainingProgramResponse create(TrainingProgramRequest request) {
        if (trainingProgramRepository.existsByCode(request.getCode())) {
            throw new RuntimeException("Program code already exists: " + request.getCode());
        }

        TrainingProgram program = trainingProgramMapper.toEntity(request);
        
        if (request.getMajorId() != null) {
            Major major = majorRepository.findById(request.getMajorId())
                    .orElseThrow(() -> new EntityNotFoundException("Major not found: " + request.getMajorId()));
            program.setMajor(major);
        }

        return trainingProgramMapper.toResponse(trainingProgramRepository.save(program));
    }

    @Override
    @Transactional
    public TrainingProgramResponse update(UUID id, TrainingProgramRequest request) {
        TrainingProgram program = trainingProgramRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Training Program not found with id: " + id));

        trainingProgramMapper.updateEntity(request, program);

        if (request.getMajorId() != null) {
            Major major = majorRepository.findById(request.getMajorId())
                    .orElseThrow(() -> new EntityNotFoundException("Major not found"));
            program.setMajor(major);
        }

        return trainingProgramMapper.toResponse(trainingProgramRepository.save(program));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        TrainingProgram program = trainingProgramRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Training Program not found with id: " + id));
        trainingProgramRepository.delete(program);
    }

    @Override
    public TrainingProgramResponse getByMajorId(UUID majorId) {
        List<TrainingProgram> programs = trainingProgramRepository.findByMajorId(majorId);
        if (programs.isEmpty()) {
            return null;
        }
        return trainingProgramMapper.toResponse(programs.get(0));
    }

    @Override
    public List<com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse> getCoursesByProgramId(UUID programId) {
        return trainingProgramCourseRepository.findByTrainingProgramIdOrderBySemesterAsc(programId).stream()
                .map(tpc -> com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse.builder()
                        .id(tpc.getId())
                        .courseId(tpc.getCourse().getId())
                        .courseCode(tpc.getCourse().getCode())
                        .courseName(tpc.getCourse().getName())
                        .credits(tpc.getCourse().getCredits())
                        .semester(tpc.getSemester())
                        .isRequired(tpc.getIsRequired())
                        .note(tpc.getNote())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse assignCourseToProgram(UUID programId, com.edusys.modules.academic.dto.request.TrainingProgramCourseRequest request) {
        TrainingProgram program = trainingProgramRepository.findById(programId)
                .orElseThrow(() -> new EntityNotFoundException("Program not found"));
        com.edusys.modules.academic.entity.Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));
        
        com.edusys.modules.academic.entity.TrainingProgramCourse tpc = new com.edusys.modules.academic.entity.TrainingProgramCourse();
        tpc.setTrainingProgram(program);
        tpc.setCourse(course);
        tpc.setSemester(request.getSemester());
        tpc.setIsRequired(request.getIsRequired() != null ? request.getIsRequired() : true);
        tpc.setNote(request.getNote());
        
        tpc = trainingProgramCourseRepository.save(tpc);
        return mapToCourseResponse(tpc);
    }

    @Override
    @Transactional
    public com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse updateCourseInProgram(UUID programId, UUID mappingId, com.edusys.modules.academic.dto.request.TrainingProgramCourseRequest request) {
        com.edusys.modules.academic.entity.TrainingProgramCourse tpc = trainingProgramCourseRepository.findById(mappingId)
                .orElseThrow(() -> new EntityNotFoundException("Mapping not found"));
        
        if (!tpc.getTrainingProgram().getId().equals(programId)) {
            throw new RuntimeException("Mapping does not belong to this program");
        }
        
        if (request.getCourseId() != null && !request.getCourseId().equals(tpc.getCourse().getId())) {
            com.edusys.modules.academic.entity.Course course = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new EntityNotFoundException("Course not found"));
            tpc.setCourse(course);
        }
        
        if (request.getSemester() != null) tpc.setSemester(request.getSemester());
        if (request.getIsRequired() != null) tpc.setIsRequired(request.getIsRequired());
        if (request.getNote() != null) tpc.setNote(request.getNote());
        
        tpc = trainingProgramCourseRepository.save(tpc);
        return mapToCourseResponse(tpc);
    }

    @Override
    @Transactional
    public void removeCourseFromProgram(UUID programId, UUID mappingId) {
        com.edusys.modules.academic.entity.TrainingProgramCourse tpc = trainingProgramCourseRepository.findById(mappingId)
                .orElseThrow(() -> new EntityNotFoundException("Mapping not found"));
        if (!tpc.getTrainingProgram().getId().equals(programId)) {
            throw new RuntimeException("Mapping does not belong to this program");
        }
        trainingProgramCourseRepository.delete(tpc);
    }

    private com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse mapToCourseResponse(com.edusys.modules.academic.entity.TrainingProgramCourse tpc) {
        return com.edusys.modules.academic.dto.response.TrainingProgramCourseResponse.builder()
                .id(tpc.getId())
                .courseId(tpc.getCourse().getId())
                .courseCode(tpc.getCourse().getCode())
                .courseName(tpc.getCourse().getName())
                .credits(tpc.getCourse().getCredits())
                .semester(tpc.getSemester())
                .isRequired(tpc.getIsRequired())
                .note(tpc.getNote())
                .build();
    }
}
