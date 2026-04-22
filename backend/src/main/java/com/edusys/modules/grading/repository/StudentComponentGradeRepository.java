package com.edusys.modules.grading.repository;

import com.edusys.modules.grading.entity.StudentComponentGrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface StudentComponentGradeRepository extends JpaRepository<StudentComponentGrade, UUID> {
    List<StudentComponentGrade> findByRegistrationId(UUID registrationId);
    List<StudentComponentGrade> findByGradeComponentId(UUID componentId);
}
