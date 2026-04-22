package com.edusys.modules.registration.service.impl;

import com.edusys.modules.academic.entity.Course;
import com.edusys.modules.academic.repository.CourseRepository;
import com.edusys.modules.registration.dto.request.EquivalentCourseRequest;
import com.edusys.modules.registration.dto.response.EquivalentCourseResponse;
import com.edusys.modules.registration.entity.EquivalentCourse;
import com.edusys.modules.registration.mapper.EquivalentCourseMapper;
import com.edusys.modules.registration.repository.EquivalentCourseRepository;
import com.edusys.modules.registration.service.EquivalentCourseService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EquivalentCourseServiceImpl implements EquivalentCourseService {

    private final EquivalentCourseRepository equivalentCourseRepository;
    private final CourseRepository courseRepository;
    private final EquivalentCourseMapper equivalentCourseMapper;

    @Override
    public List<EquivalentCourseResponse> getAll() {
        return equivalentCourseRepository.findAll().stream()
                .map(equivalentCourseMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public EquivalentCourseResponse create(EquivalentCourseRequest request) {
        EquivalentCourse entity = equivalentCourseMapper.toEntity(request);

        Course original = courseRepository.findById(request.getOriginalCourseId())
                .orElseThrow(() -> new EntityNotFoundException("Original course not found"));
        Course equivalent = courseRepository.findById(request.getEquivalentCourseId())
                .orElseThrow(() -> new EntityNotFoundException("Equivalent course not found"));

        entity.setOriginalCourse(original);
        entity.setEquivalentCourse(equivalent);

        return equivalentCourseMapper.toResponse(equivalentCourseRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        EquivalentCourse entity = equivalentCourseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Equivalent Course not found"));
        equivalentCourseRepository.delete(entity);
    }
}
