package com.paymentorchestrator.activities;

import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import com.paymentorchestrator.exception.PaymentException;
import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface PaymentActivities {
    @ActivityMethod
    PaymentResponse validatePayment(PaymentRequest request) throws PaymentException;

    @ActivityMethod
    PaymentResponse authorizePayment(PaymentRequest request) throws PaymentException;

    @ActivityMethod
    PaymentResponse capturePayment(String paymentId, PaymentRequest request) throws PaymentException;

    @ActivityMethod
    PaymentResponse refundPayment(String paymentId, PaymentRequest request) throws PaymentException;

    @ActivityMethod
    void savePaymentState(PaymentResponse response);

    @ActivityMethod
    PaymentResponse getPaymentStatus(String paymentId);
}
