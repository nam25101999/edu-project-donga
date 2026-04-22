package com.edusys.modules.grading.service.impl;

import com.edusys.modules.grading.dto.request.GradeComponentRequest;
import com.edusys.modules.grading.dto.response.GradeComponentResponse;
import com.edusys.modules.grading.entity.GradeComponent;
import com.edusys.modules.grading.mapper.GradeComponentMapper;
import com.edusys.modules.grading.repository.GradeComponentRepository;
import com.edusys.modules.grading.service.GradeComponentService;
import com.edusys.modules.scheduling.entity.CourseSection;
import com.edusys.modules.scheduling.repository.CourseSectionRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GradeComponentServiceImpl implements GradeComponentService {

    private final GradeComponentRepository gradeComponentRepository;
    private final CourseSectionRepository courseSectionRepository;
    private final GradeComponentMapper gradeComponentMapper;

    @Override
    public List<GradeComponentResponse> getBySection(UUID sectionId) {
        return gradeComponentRepository.findByCourseSectionId(sectionId).stream()
                .map(gradeComponentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public GradeComponentResponse create(GradeComponentRequest request) {
        GradeComponent entity = gradeComponentMapper.toEntity(request);
        
        if (request.getCourseSectionId() != null) {
            CourseSection section = courseSectionRepository.findById(request.getCourseSectionId())
                    .orElseThrow(() -> new EntityNotFoundException("Course Section not found"));
            entity.setCourseSection(section);
        }

        return gradeComponentMapper.toResponse(gradeComponentRepository.save(entity));
    }

    @Override
    @Transactional
    public GradeComponentResponse update(UUID id, GradeComponentRequest request) {
        GradeComponent entity = gradeComponentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Grade Component not found with id: " + id));
        
        gradeComponentMapper.updateEntity(request, entity);
        
        if (request.getCourseSectionId() != null) {
            CourseSection section = courseSectionRepository.findById(request.getCourseSectionId())
                    .orElseThrow(() -> new EntityNotFoundException("Course Section not found"));
            entity.setCourseSection(section);
        }

        return gradeComponentMapper.toResponse(gradeComponentRepository.save(entity));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        GradeComponent entity = gradeComponentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Grade Component not found with id: " + id));
        gradeComponentRepository.delete(entity);
    }
}
