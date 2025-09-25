package com.paymentorchestrator.controller;


import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import com.paymentorchestrator.dto.PaymentStatus;
import com.paymentorchestrator.service.PaymentOrchestratorService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentOrchestratorService orchestratorService;

    @Autowired
    public PaymentController(PaymentOrchestratorService orchestratorService) {
        this.orchestratorService = orchestratorService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(@Valid @RequestBody PaymentRequest request) {
        log.info("Payment request: {} request start", request.getPaymentId());

        try {
            PaymentResponse response = orchestratorService.processPayment(request);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);

        } catch (Exception e) {
            log.error("Error processing payment request: {}", request.getPaymentId(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{paymentId}/status")
    public ResponseEntity<PaymentStatus> getPaymentStatus(@PathVariable String paymentId) {
        log.info("Get payment status: {} request start", paymentId);

        try {
            PaymentStatus status = orchestratorService.getPaymentStatus(paymentId);
            return ResponseEntity.ok(status);

        } catch (Exception e) {
            log.error("Error getting payment status: {}", paymentId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/{paymentId}/cancel")
    public ResponseEntity<Void> cancelPayment(@PathVariable String paymentId) {
        log.info("Cancel payment: {} request start", paymentId);

        try {
            orchestratorService.cancelPayment(paymentId);
            return ResponseEntity.ok().build();

        } catch (Exception e) {
            log.error("Error cancelling payment: {}", paymentId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/{paymentId}/refund")
    public ResponseEntity<Void> refundPayment(@PathVariable String paymentId) {
        log.info("Refund payment: {} request start", paymentId);

        try {
            orchestratorService.refundPayment(paymentId);
            return ResponseEntity.ok().build();

        } catch (Exception e) {
            log.error("Error refunding payment: {}", paymentId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}