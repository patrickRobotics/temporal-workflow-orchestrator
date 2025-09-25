package com.paymentorchestrator.enums;

public enum PaymentState {
    PENDING("pending"),
    AUTHORIZED("authorized"),
    CAPTURED("captured"),
    COMPLETED("completed"),
    FAILED("failed"),
    CANCELLED("cancelled"),
    REFUNDED("refunded"),
    PARTIALLY_REFUNDED("partially_refunded"),
    EXPIRED("expired");

    private final String value;

    PaymentState(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public boolean isFinalState() {
        return this == COMPLETED || this == FAILED ||
                this == CANCELLED || this == REFUNDED || this == EXPIRED;
    }
}
