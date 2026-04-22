package com.edusys.modules.exams.repository;

import com.edusys.modules.exams.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExamRepository extends JpaRepository<Exam, UUID> {
    List<Exam> findBySemesterId(UUID semesterId);
    List<Exam> findByCourseSectionId(UUID courseSectionId);
}
