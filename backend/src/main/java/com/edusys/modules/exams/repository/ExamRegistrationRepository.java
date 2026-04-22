package com.edusys.modules.exams.repository;

import com.edusys.modules.exams.entity.ExamRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExamRegistrationRepository extends JpaRepository<ExamRegistration, UUID> {
    List<ExamRegistration> findByExamId(UUID examId);
    List<ExamRegistration> findByExamRoomId(UUID examRoomId);
    List<ExamRegistration> findByStudentId(UUID studentId);
    long countByExamRoomId(UUID examRoomId);
}
