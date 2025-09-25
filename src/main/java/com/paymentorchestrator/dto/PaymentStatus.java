package com.paymentorchestrator.dto;

import com.paymentorchestrator.enums.PaymentState;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class PaymentStatus {
    // Getters and Setters
    private String paymentId;
    private PaymentState currentState;
    private PaymentState previousState;
    private String message;
    private LocalDateTime timestamp;
    private String workflowId;
    private String runId;

    public PaymentStatus() {}

    public PaymentStatus(String paymentId, PaymentState currentState, String message) {
        this.paymentId = paymentId;
        this.currentState = currentState;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

}