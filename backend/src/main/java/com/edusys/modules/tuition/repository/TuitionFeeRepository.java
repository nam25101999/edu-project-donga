package com.edusys.modules.tuition.repository;

import com.edusys.modules.tuition.entity.TuitionFee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TuitionFeeRepository extends JpaRepository<TuitionFee, UUID> {
    List<TuitionFee> findByProgramId(UUID programId);
    List<TuitionFee> findByCourseYear(String courseYear);
}
