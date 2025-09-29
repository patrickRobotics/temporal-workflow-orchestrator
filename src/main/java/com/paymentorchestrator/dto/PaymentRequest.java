package com.paymentorchestrator.dto;


import com.paymentorchestrator.enums.Currency;
import com.paymentorchestrator.enums.PaymentMethod;
import com.paymentorchestrator.enums.PaymentProvider;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Map;

@Setter
@Getter
public class PaymentRequest {
    // Getters and Setters
    @NotNull
    @Size(min = 1, max = 100)
    private String paymentId;

    @NotNull
    @Positive
    private BigDecimal amount;

    @NotNull
    private Currency currency;

    @NotNull
    private PaymentMethod paymentMethod;

    @NotNull
    private PaymentProvider provider;

    @NotNull
    @Size(min = 1, max = 100)
    private String customerId;

    @Size(max = 500)
    private String description;

    private Map<String, Object> metadata;

    private String callbackUrl;

    // Constructors
    public PaymentRequest() {}

    public PaymentRequest(
            String paymentId, BigDecimal amount, Currency currency,
            PaymentMethod paymentMethod, PaymentProvider provider, String customerId) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.currency = currency;
        this.paymentMethod = paymentMethod;
        this.provider = provider;
        this.customerId = customerId;
    }
}