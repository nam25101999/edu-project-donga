package com.edusys.modules.tuition.repository;

import com.edusys.modules.tuition.entity.StudentTuition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentTuitionRepository extends JpaRepository<StudentTuition, UUID> {
    List<StudentTuition> findByStudentId(UUID studentId);
    Optional<StudentTuition> findByStudentIdAndSemesterId(UUID studentId, UUID semesterId);

    @org.springframework.data.jpa.repository.Query("SELECT SUM(st.paidAmount) FROM StudentTuition st")
    java.math.BigDecimal sumTotalAmount();
}
