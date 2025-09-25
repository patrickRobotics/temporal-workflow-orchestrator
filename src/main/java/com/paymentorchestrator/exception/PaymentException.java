package com.paymentorchestrator.exception;

public class PaymentException extends Exception {
    private final String paymentId;
    private final String errorCode;

    public PaymentException(String message, String paymentId, String errorCode) {
        super(message);
        this.paymentId = paymentId;
        this.errorCode = errorCode;
    }

    public PaymentException(String message, String paymentId, String errorCode, Throwable cause) {
        super(message, cause);
        this.paymentId = paymentId;
        this.errorCode = errorCode;
    }

    public String getPaymentId() { return paymentId; }
    public String getErrorCode() { return errorCode; }
}
