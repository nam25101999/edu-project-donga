package com.edusys.modules.academic.repository;

import com.edusys.modules.academic.entity.TrainingProgram;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TrainingProgramRepository extends JpaRepository<TrainingProgram, UUID> {
    Optional<TrainingProgram> findByCode(String code);
    List<TrainingProgram> findByMajorId(UUID majorId);
    List<TrainingProgram> findByMajorDepartmentId(UUID departmentId);
    boolean existsByCode(String code);
}
