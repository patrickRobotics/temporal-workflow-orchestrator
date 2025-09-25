package com.paymentorchestrator.dto;

import com.paymentorchestrator.enums.PaymentProvider;
import com.paymentorchestrator.enums.PaymentState;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Setter
@Getter
public class PaymentResponse {
    // Getters and Setters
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

}