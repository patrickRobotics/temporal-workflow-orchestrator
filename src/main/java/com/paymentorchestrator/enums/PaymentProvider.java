package com.paymentorchestrator.enums;

public enum PaymentProvider {
    STRIPE("stripe"),
    PAYPAL("paypal"),
    SQUARE("square"),
    ADYEN("adyen"),
    RAZORPAY("razorpay");

    private final String value;

    PaymentProvider(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
