package com.edusys.modules.registration.repository;

import com.edusys.modules.registration.entity.CourseRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CourseRegistrationRepository extends JpaRepository<CourseRegistration, UUID> {
    List<CourseRegistration> findByStudentId(UUID studentId);
    List<CourseRegistration> findByRegistrationPeriodId(UUID registrationPeriodId);
    List<CourseRegistration> findByCourseSectionId(UUID courseSectionId);
    List<CourseRegistration> findByStudentIdAndCourseSectionSemesterId(UUID studentId, UUID semesterId);
}
