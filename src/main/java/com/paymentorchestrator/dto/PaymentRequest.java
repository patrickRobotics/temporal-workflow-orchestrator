package com.paymentorchestrator.dto;


import com.paymentorchestrator.enums.Currency;
import com.paymentorchestrator.enums.PaymentMethod;
import com.paymentorchestrator.enums.PaymentProvider;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.Map;

public class PaymentRequest {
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

    // Getters and Setters
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Currency getCurrency() { return currency; }
    public void setCurrency(Currency currency) { this.currency = currency; }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }

    public PaymentProvider getProvider() { return provider; }
    public void setProvider(PaymentProvider provider) { this.provider = provider; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Map<String, Object> getMetadata() { return metadata; }
    public void setMetadata(Map<String, Object> metadata) { this.metadata = metadata; }

    public String getCallbackUrl() { return callbackUrl; }
    public void setCallbackUrl(String callbackUrl) { this.callbackUrl = callbackUrl; }
}