package com.paymentorchestrator.exception;

public class PaymentTimeoutException extends PaymentException {
    public PaymentTimeoutException(String paymentId) {
        super("Payment processing timeout", paymentId, "PAYMENT_TIMEOUT");
    }
}
