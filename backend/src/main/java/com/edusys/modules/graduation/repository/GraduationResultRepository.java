package com.edusys.modules.graduation.repository;

import com.edusys.modules.graduation.entity.GraduationResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface GraduationResultRepository extends JpaRepository<GraduationResult, UUID> {
    Optional<GraduationResult> findByStudentId(UUID studentId);
}
