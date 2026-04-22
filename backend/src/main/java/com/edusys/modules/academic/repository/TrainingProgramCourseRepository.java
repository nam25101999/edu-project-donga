package com.edusys.modules.academic.repository;

import com.edusys.modules.academic.entity.TrainingProgramCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TrainingProgramCourseRepository extends JpaRepository<TrainingProgramCourse, UUID> {
    @org.springframework.data.jpa.repository.EntityGraph(attributePaths = {"course"})
    List<TrainingProgramCourse> findByTrainingProgramIdOrderBySemesterAsc(UUID trainingProgramId);
    
    List<TrainingProgramCourse> findByTrainingProgramId(UUID trainingProgramId);
    List<TrainingProgramCourse> findByCourseId(UUID courseId);
}
