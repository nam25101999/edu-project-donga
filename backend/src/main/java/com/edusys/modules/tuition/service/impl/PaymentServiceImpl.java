package com.edusys.modules.tuition.service.impl;

import com.edusys.modules.staff.entity.Employee;
import com.edusys.modules.staff.repository.EmployeeRepository;
import com.edusys.modules.tuition.dto.request.PaymentRequest;
import com.edusys.modules.tuition.dto.response.PaymentResponse;
import com.edusys.modules.tuition.entity.Payment;
import com.edusys.modules.tuition.entity.StudentTuition;
import com.edusys.modules.tuition.mapper.PaymentMapper;
import com.edusys.modules.tuition.repository.PaymentRepository;
import com.edusys.modules.tuition.repository.StudentTuitionRepository;
import com.edusys.modules.tuition.service.PaymentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final StudentTuitionRepository studentTuitionRepository;
    private final EmployeeRepository employeeRepository;
    private final PaymentMapper paymentMapper;

    @Override
    public List<PaymentResponse> getByTuition(UUID tuitionId) {
        return paymentRepository.findByStudentTuitionId(tuitionId).stream()
                .map(paymentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public PaymentResponse recordPayment(PaymentRequest request) {
        StudentTuition tuition = studentTuitionRepository.findById(request.getStudentTuitionId())
                .orElseThrow(() -> new EntityNotFoundException("Tuition record not found"));

        Payment entity = paymentMapper.toEntity(request);
        entity.setStudentTuition(tuition);
        entity.setPaymentDate(LocalDateTime.now());
        
        if (request.getCashierId() != null) {
            Employee cashier = employeeRepository.findById(request.getCashierId())
                    .orElseThrow(() -> new EntityNotFoundException("Cashier not found"));
            entity.setCashier(cashier);
        }

        // Save payment
        entity = paymentRepository.save(entity);

        // Update tuition balance
        tuition.setPaidAmount(tuition.getPaidAmount().add(request.getAmountPaid()));
        tuition.setDebtAmount(tuition.getNetAmount().subtract(tuition.getPaidAmount()));
        tuition.setStatus(calculateStatus(tuition));
        studentTuitionRepository.save(tuition);

        return paymentMapper.toResponse(entity);
    }

    @Override
    @Transactional
    public void deletePayment(UUID id) {
        Payment entity = paymentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Payment record not found"));
        
        // Reverse balance update before deleting
        StudentTuition tuition = entity.getStudentTuition();
        tuition.setPaidAmount(tuition.getPaidAmount().subtract(entity.getAmountPaid()));
        tuition.setDebtAmount(tuition.getNetAmount().subtract(tuition.getPaidAmount()));
        tuition.setStatus(calculateStatus(tuition));
        studentTuitionRepository.save(tuition);

        paymentRepository.delete(entity);
    }

    private int calculateStatus(StudentTuition entity) {
        if (entity.getPaidAmount().compareTo(BigDecimal.ZERO) == 0) return 0; // UNPAID
        if (entity.getPaidAmount().compareTo(entity.getNetAmount()) >= 0) return 2; // PAID
        return 1; // PARTIAL
    }
}
