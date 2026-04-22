package com.edusys.modules.tuition.controller;

import com.edusys.core.base.ApiResponse;
import com.edusys.modules.tuition.dto.request.PaymentRequest;
import com.edusys.modules.tuition.dto.response.PaymentResponse;
import com.edusys.modules.tuition.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping("/tuition/{tuitionId}")
    public ResponseEntity<ApiResponse<List<PaymentResponse>>> getByTuition(@PathVariable("tuitionId") UUID tuitionId) {
        return ResponseEntity.ok(ApiResponse.success(paymentService.getByTuition(tuitionId)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'KE_TOAN')")
    public ResponseEntity<ApiResponse<PaymentResponse>> recordPayment(@Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(ApiResponse.success(paymentService.recordPayment(request)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deletePayment(@PathVariable("id") UUID id) {
        paymentService.deletePayment(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
