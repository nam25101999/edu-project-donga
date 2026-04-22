package com.edusys.modules.grading.repository;

import com.edusys.modules.grading.entity.StudentSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentSummaryRepository extends JpaRepository<StudentSummary, UUID> {
    Optional<StudentSummary> findByRegistrationId(UUID registrationId);
}
