package com.paymentorchestrator.workflow;

import com.paymentorchestrator.activities.NotificationActivities;
import com.paymentorchestrator.activities.PaymentActivities;
import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import com.paymentorchestrator.enums.PaymentState;
import com.paymentorchestrator.exception.PaymentException;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;

@Slf4j
public class PaymentWorkflowImpl implements PaymentWorkflow {
    private PaymentResponse currentPaymentResponse;
    private boolean cancelled = false;
    private boolean refundRequested = false;

    private final PaymentActivities paymentActivities = Workflow.newActivityStub(
            PaymentActivities.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofMinutes(5))
                    .setHeartbeatTimeout(Duration.ofSeconds(30))
                    .setRetryOptions(RetryOptions.newBuilder()
                            .setInitialInterval(Duration.ofSeconds(1))
                            .setMaximumInterval(Duration.ofMinutes(1))
                            .setBackoffCoefficient(2.0)
                            .setMaximumAttempts(3)
                            .build())
                    .build()
    );

    private final NotificationActivities notificationActivities = Workflow.newActivityStub(
            NotificationActivities.class,
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofMinutes(2))
                    .setRetryOptions(RetryOptions.newBuilder()
                            .setInitialInterval(Duration.ofSeconds(1))
                            .setMaximumInterval(Duration.ofSeconds(30))
                            .setBackoffCoefficient(2.0)
                            .setMaximumAttempts(5)
                            .build())
                    .build()
    );

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Starting payment workflow for: {}", request.getPaymentId());

        try {
            // Step 1: Validate Payment
            currentPaymentResponse = paymentActivities.validatePayment(request);
            paymentActivities.savePaymentState(currentPaymentResponse);

            if (cancelled) {
                return handleCancellation();
            }

            // Step 3: Capture Payment
            currentPaymentResponse = paymentActivities.capturePayment(request.getPaymentId(), request);
            currentPaymentResponse.setState(PaymentState.COMPLETED);
            paymentActivities.savePaymentState(currentPaymentResponse);

            // Step 4: Send Notifications
            notificationActivities.sendPaymentNotification(currentPaymentResponse);

            if (request.getCallbackUrl() != null) {
                notificationActivities.sendWebhookNotification(currentPaymentResponse, request.getCallbackUrl());
            }

            // Handle refund if requested during processing
            if (refundRequested) {
                return handleRefund(request);
            }

            log.info("Payment workflow completed successfully: {}", request.getPaymentId());
            return currentPaymentResponse;

        } catch (PaymentException e) {
            log.error("Payment workflow failed: {}", request.getPaymentId(), e);
            return handlePaymentFailure(e);
        }
    }

    @Override
    public void cancelPayment() {
        log.info("Payment cancellation requested");
        cancelled = true;
    }

    @Override
    public void refundPayment() {
        log.info("Payment refund requested");
        refundRequested = true;
    }

    @Override
    public PaymentResponse getPaymentStatus() {
        return currentPaymentResponse;
    }

    @Override
    public String getCurrentState() {
        return currentPaymentResponse != null ?
                currentPaymentResponse.getState().getValue() : "UNKNOWN";
    }

    private PaymentResponse handleCancellation() {
        log.info("Handling payment cancellation");

        if (currentPaymentResponse != null) {
            currentPaymentResponse.setState(PaymentState.CANCELLED);
            currentPaymentResponse.setFailureReason("Payment cancelled by user");
            paymentActivities.savePaymentState(currentPaymentResponse);
            notificationActivities.sendPaymentNotification(currentPaymentResponse);
        }

        return currentPaymentResponse;
    }

    private PaymentResponse handleRefund(PaymentRequest request) {
        log.info("Handling payment refund");

        try {
            currentPaymentResponse = paymentActivities.refundPayment(request.getPaymentId(), request);
            paymentActivities.savePaymentState(currentPaymentResponse);
            notificationActivities.sendPaymentNotification(currentPaymentResponse);

        } catch (PaymentException e) {
            log.error("Refund failed", e);
            currentPaymentResponse.setFailureReason("Refund failed: " + e.getMessage());
        }

        return currentPaymentResponse;
    }

    private PaymentResponse handlePaymentFailure(PaymentException e) {
        if (currentPaymentResponse == null) {
            currentPaymentResponse = new PaymentResponse();
            currentPaymentResponse.setPaymentId(e.getPaymentId());
        }

        currentPaymentResponse.setState(PaymentState.FAILED);
        currentPaymentResponse.setFailureReason(e.getMessage());
        paymentActivities.savePaymentState(currentPaymentResponse);
        notificationActivities.sendPaymentNotification(currentPaymentResponse);

        return currentPaymentResponse;
    }
}
