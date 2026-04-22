package com.edusys.modules.graduation.repository;

import com.edusys.modules.graduation.entity.GraduationCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface GraduationConditionRepository extends JpaRepository<GraduationCondition, UUID> {
    List<GraduationCondition> findByTrainingProgramIdAndAppliedCohort(UUID programId, String cohort);
}
