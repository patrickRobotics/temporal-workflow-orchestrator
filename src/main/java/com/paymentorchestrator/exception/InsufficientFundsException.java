package com.paymentorchestrator.exception;

public class InsufficientFundsException extends PaymentException {
    public InsufficientFundsException(String paymentId) {
        super("Insufficient funds for payment", paymentId, "INSUFFICIENT_FUNDS");
    }
}
