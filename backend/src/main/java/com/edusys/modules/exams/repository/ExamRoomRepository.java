package com.edusys.modules.exams.repository;

import com.edusys.modules.exams.entity.ExamRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExamRoomRepository extends JpaRepository<ExamRoom, UUID> {
    List<ExamRoom> findByExamId(UUID examId);
}
