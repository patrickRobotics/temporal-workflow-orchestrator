package com.paymentorchestrator.dto;

import com.paymentorchestrator.enums.PaymentProvider;
import com.paymentorchestrator.enums.PaymentState;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

public class PaymentResponse {
    private String paymentId;
    private String transactionId;
    private PaymentState state;
    private PaymentProvider provider;
    private BigDecimal amount;
    private String currency;
    private String customerId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String failureReason;
    private Map<String, Object> metadata;

    // Constructors
    public PaymentResponse() {}

    public PaymentResponse(String paymentId, PaymentState state) {
        this.paymentId = paymentId;
        this.state = state;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public PaymentState getState() { return state; }
    public void setState(PaymentState state) { this.state = state; }

    public PaymentProvider getProvider() { return provider; }
    public void setProvider(PaymentProvider provider) { this.provider = provider; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }

    public Map<String, Object> getMetadata() { return metadata; }
    public void setMetadata(Map<String, Object> metadata) { this.metadata = metadata; }
}