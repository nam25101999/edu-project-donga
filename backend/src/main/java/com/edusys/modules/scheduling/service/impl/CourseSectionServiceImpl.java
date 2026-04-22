package com.edusys.modules.scheduling.service.impl;

import com.edusys.modules.academic.entity.Course;
import com.edusys.modules.academic.repository.CourseRepository;
import com.edusys.modules.scheduling.dto.request.CourseSectionRequest;
import com.edusys.modules.scheduling.dto.response.CourseSectionResponse;
import com.edusys.modules.scheduling.entity.CourseSection;
import com.edusys.modules.scheduling.entity.Semester;
import com.edusys.modules.scheduling.mapper.CourseSectionMapper;
import com.edusys.modules.scheduling.repository.CourseSectionRepository;
import com.edusys.modules.scheduling.repository.SemesterRepository;
import com.edusys.modules.scheduling.service.CourseSectionService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseSectionServiceImpl implements CourseSectionService {

    private final CourseSectionRepository courseSectionRepository;
    private final CourseRepository courseRepository;
    private final SemesterRepository semesterRepository;
    private final CourseSectionMapper courseSectionMapper;

    @Override
    public List<CourseSectionResponse> getAll() {
        return courseSectionRepository.findAll().stream()
                .map(courseSectionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseSectionResponse> getByDepartmentId(UUID departmentId) {
        return courseSectionRepository.findByCourseDepartmentId(departmentId).stream()
                .map(courseSectionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CourseSectionResponse getById(UUID id) {
        return courseSectionRepository.findById(id)
                .map(courseSectionMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Course Section not found with id: " + id));
    }

    @Override
    @Transactional
    public CourseSectionResponse create(CourseSectionRequest request) {
        if (courseSectionRepository.findByCode(request.getCode()).isPresent()) {
            throw new RuntimeException("Section code already exists: " + request.getCode());
        }

        CourseSection entity = courseSectionMapper.toEntity(request);

        if (request.getCourseId() != null) {
            Course course = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new EntityNotFoundException("Course not found"));
            entity.setCourse(course);
        }

        if (request.getSemesterId() != null) {
            Semester semester = semesterRepository.findById(request.getSemesterId())
                    .orElseThrow(() -> new EntityNotFoundException("Semester not found"));
            entity.setSemester(semester);
        }

        return courseSectionMapper.toResponse(courseSectionRepository.save(entity));
    }

    @Override
    @Transactional
    public CourseSectionResponse update(UUID id, CourseSectionRequest request) {
        CourseSection entity = courseSectionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Course Section not found with id: " + id));
        
        courseSectionMapper.updateEntity(request, entity);

        if (request.getCourseId() != null) {
            Course course = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new EntityNotFoundException("Course not found"));
            entity.setCourse(course);
        }

        if (request.getSemesterId() != null) {
            Semester semester = semesterRepository.findById(request.getSemesterId())
                    .orElseThrow(() -> new EntityNotFoundException("Semester not found"));
            entity.setSemester(semester);
        }

        return courseSectionMapper.toResponse(courseSectionRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        CourseSection entity = courseSectionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Course Section not found with id: " + id));
        courseSectionRepository.delete(entity);
    }
}
