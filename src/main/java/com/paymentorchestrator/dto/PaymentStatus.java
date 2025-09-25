package com.paymentorchestrator.dto;

import com.paymentorchestrator.enums.PaymentState;

import java.time.LocalDateTime;

public class PaymentStatus {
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

    // Getters and Setters
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public PaymentState getCurrentState() { return currentState; }
    public void setCurrentState(PaymentState currentState) { this.currentState = currentState; }

    public PaymentState getPreviousState() { return previousState; }
    public void setPreviousState(PaymentState previousState) { this.previousState = previousState; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getWorkflowId() { return workflowId; }
    public void setWorkflowId(String workflowId) { this.workflowId = workflowId; }

    public String getRunId() { return runId; }
    public void setRunId(String runId) { this.runId = runId; }
}