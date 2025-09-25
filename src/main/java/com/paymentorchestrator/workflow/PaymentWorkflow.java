package com.paymentorchestrator.workflow;

import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import io.temporal.workflow.QueryMethod;
import io.temporal.workflow.SignalMethod;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface PaymentWorkflow {

    @WorkflowMethod
    PaymentResponse processPayment(PaymentRequest request);

    @SignalMethod
    void cancelPayment();

    @SignalMethod
    void refundPayment();

    @QueryMethod
    PaymentResponse getPaymentStatus();

    @QueryMethod
    String getCurrentState();
}