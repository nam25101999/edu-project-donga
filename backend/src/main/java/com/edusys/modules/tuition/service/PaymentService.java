package com.edusys.modules.tuition.service;

import com.edusys.modules.tuition.dto.request.PaymentRequest;
import com.edusys.modules.tuition.dto.response.PaymentResponse;

import java.util.List;
import java.util.UUID;

public interface PaymentService {
    List<PaymentResponse> getByTuition(UUID tuitionId);
    PaymentResponse recordPayment(PaymentRequest request);
    void deletePayment(UUID id);
}
