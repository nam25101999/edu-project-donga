package com.edusys.modules.tuition.repository;

import com.edusys.modules.tuition.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    List<Payment> findByStudentTuitionId(UUID tuitionId);
}
