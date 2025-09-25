package com.paymentorchestrator.service;

import com.paymentorchestrator.config.TemporalConfig;
import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import com.paymentorchestrator.dto.PaymentStatus;
import com.paymentorchestrator.enums.PaymentState;
import com.paymentorchestrator.workflow.PaymentWorkflow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@Slf4j
public class PaymentOrchestratorService {
    private final WorkflowClient workflowClient;

    @Autowired
    public PaymentOrchestratorService(WorkflowClient workflowClient) {
        this.workflowClient = workflowClient;
    }

    public PaymentResponse processPayment(PaymentRequest request) {
        log.info("Starting payment orchestration for: {}", request.getPaymentId());

        WorkflowOptions options = WorkflowOptions.newBuilder()
                .setWorkflowId("payment-" + request.getPaymentId())
                .setTaskQueue(TemporalConfig.PAYMENT_TASK_QUEUE)
                .setWorkflowExecutionTimeout(Duration.ofMinutes(10))
                .setWorkflowTaskTimeout(Duration.ofMinutes(1))
                .build();

        PaymentWorkflow workflow = workflowClient.newWorkflowStub(PaymentWorkflow.class, options);

        // Start workflow asynchronously
        WorkflowClient.start(workflow::processPayment, request);

        // Return immediate response
        PaymentResponse response = new PaymentResponse(request.getPaymentId(), PaymentState.PENDING);
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency().getCode());
        response.setCustomerId(request.getCustomerId());
        response.setProvider(request.getProvider());

        log.info("Payment workflow started: {}", request.getPaymentId());
        return response;
    }

    public PaymentStatus getPaymentStatus(String paymentId) {
        log.info("Getting payment status for: {}", paymentId);

        try {
            String workflowId = "payment-" + paymentId;
            PaymentWorkflow workflow = workflowClient.newWorkflowStub(PaymentWorkflow.class, workflowId);

            PaymentResponse response = workflow.getPaymentStatus();
            String currentState = workflow.getCurrentState();

            PaymentStatus status = new PaymentStatus();
            status.setPaymentId(paymentId);
            status.setWorkflowId(workflowId);

            if (response != null) {
                status.setCurrentState(response.getState());
                status.setMessage("Payment is in " + response.getState().getValue() + " state");
            } else {
                status.setCurrentState(PaymentState.valueOf(currentState.toUpperCase()));
                status.setMessage("Payment status: " + currentState);
            }

            return status;

        } catch (Exception e) {
            log.error("Error getting payment status: {}", paymentId, e);

            PaymentStatus status = new PaymentStatus();
            status.setPaymentId(paymentId);
            status.setCurrentState(PaymentState.FAILED);
            status.setMessage("Error retrieving payment status: " + e.getMessage());
            return status;
        }
    }

    public void cancelPayment(String paymentId) {
        log.info("Cancelling payment: {}", paymentId);

        try {
            String workflowId = "payment-" + paymentId;
            PaymentWorkflow workflow = workflowClient.newWorkflowStub(PaymentWorkflow.class, workflowId);
            workflow.cancelPayment();

            log.info("Payment cancellation signal sent: {}", paymentId);

        } catch (Exception e) {
            log.error("Error cancelling payment: {}", paymentId, e);
        }
    }

    public void refundPayment(String paymentId) {
        log.info("Refunding payment: {}", paymentId);

        try {
            String workflowId = "payment-" + paymentId;
            PaymentWorkflow workflow = workflowClient.newWorkflowStub(PaymentWorkflow.class, workflowId);
            workflow.refundPayment();

            log.info("Payment refund signal sent: {}", paymentId);

        } catch (Exception e) {
            log.error("Error refunding payment: {}", paymentId, e);
        }
    }
}
