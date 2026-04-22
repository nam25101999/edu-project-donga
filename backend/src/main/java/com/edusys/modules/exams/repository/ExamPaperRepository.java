package com.edusys.modules.exams.repository;

import com.edusys.modules.exams.entity.ExamPaper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExamPaperRepository extends JpaRepository<ExamPaper, UUID> {
    List<ExamPaper> findByExamId(UUID examId);
}
