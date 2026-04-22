package com.edusys.modules.scheduling.repository;

import com.edusys.modules.scheduling.entity.CourseSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CourseSectionRepository extends JpaRepository<CourseSection, UUID> {
    Optional<CourseSection> findByCode(String code);
    List<CourseSection> findBySemesterId(UUID semesterId);
    List<CourseSection> findByCourseId(UUID courseId);
    List<CourseSection> findByCourseDepartmentId(UUID departmentId);
}
