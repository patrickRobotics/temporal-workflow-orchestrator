package com.paymentorchestrator.activities;

import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import com.paymentorchestrator.enums.PaymentState;
import com.paymentorchestrator.exception.PaymentException;
import com.paymentorchestrator.service.PaymentProviderService;
import io.temporal.activity.Activity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class PaymentActivitiesImpl implements PaymentActivities{

    private final PaymentProviderService paymentProviderService;
    private final ConcurrentHashMap<String, PaymentResponse> paymentStore = new ConcurrentHashMap<>();

    @Autowired
    public PaymentActivitiesImpl(PaymentProviderService paymentProviderService) {
        this.paymentProviderService = paymentProviderService;
    }

    @Override
    public PaymentResponse validatePayment(PaymentRequest request) throws PaymentException {
        log.info("Validating payment: {}", request.getPaymentId());

        Activity.getExecutionContext().heartbeat("Validating payment");

        // Simulate validation logic
        if (request.getAmount().signum() <= 0) {
            throw new PaymentException("Invalid amount", request.getPaymentId(), "INVALID_AMOUNT");
        }

        if (request.getCustomerId() == null || request.getCustomerId().isEmpty()) {
            throw new PaymentException("Invalid customer ID", request.getPaymentId(), "INVALID_CUSTOMER");
        }

        PaymentResponse response = new PaymentResponse(request.getPaymentId(), PaymentState.PENDING);
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency().getCode());
        response.setCustomerId(request.getCustomerId());
        response.setProvider(request.getProvider());

        log.info("Payment validation completed: {}", request.getPaymentId());
        return response;
    }

    @Override
    public PaymentResponse authorizePayment(PaymentRequest request) throws PaymentException {
        log.info("Authorizing payment: {}", request.getPaymentId());

        Activity.getExecutionContext().heartbeat("Authorizing payment");

        try {
            PaymentResponse response = paymentProviderService.authorizePayment(request);
            response.setState(PaymentState.AUTHORIZED);
            response.setUpdatedAt(LocalDateTime.now());

            log.info("Payment authorized successfully: {}", request.getPaymentId());
            return response;

        } catch (Exception e) {
            log.error("Payment authorization failed: {}", request.getPaymentId(), e);
            throw new PaymentException("Authorization failed", request.getPaymentId(), "AUTH_FAILED", e);
        }
    }

    @Override
    public PaymentResponse capturePayment(String paymentId, PaymentRequest request) throws PaymentException {
        log.info("Capturing payment: {}", paymentId);

        Activity.getExecutionContext().heartbeat("Capturing payment");

        try {
            PaymentResponse response = paymentProviderService.capturePayment(paymentId, request);
            response.setState(PaymentState.CAPTURED);
            response.setUpdatedAt(LocalDateTime.now());

            log.info("Payment captured successfully: {}", paymentId);
            return response;

        } catch (Exception e) {
            log.error("Payment capture failed: {}", paymentId, e);
            throw new PaymentException("Capture failed", paymentId, "CAPTURE_FAILED", e);
        }
    }

    @Override
    public PaymentResponse refundPayment(String paymentId, PaymentRequest request) throws PaymentException {
        log.info("Refunding payment: {}", paymentId);

        Activity.getExecutionContext().heartbeat("Refunding payment");

        try {
            PaymentResponse response = paymentProviderService.refundPayment(paymentId, request);
            response.setState(PaymentState.REFUNDED);
            response.setUpdatedAt(LocalDateTime.now());

            log.info("Payment refunded successfully: {}", paymentId);
            return response;

        } catch (Exception e) {
            log.error("Payment refund failed: {}", paymentId, e);
            throw new PaymentException("Refund failed", paymentId, "REFUND_FAILED", e);
        }
    }

    @Override
    public void savePaymentState(PaymentResponse response) {
        log.info("Saving payment state: {} - {}", response.getPaymentId(), response.getState());

        Activity.getExecutionContext().heartbeat("Saving payment state");

        paymentStore.put(response.getPaymentId(), response);

        log.info("Payment state saved: {}", response.getPaymentId());
    }

    @Override
    public PaymentResponse getPaymentStatus(String paymentId) {
        log.info("Getting payment status: {}", paymentId);

        Activity.getExecutionContext().heartbeat("Getting payment status");

        return paymentStore.get(paymentId);
    }
}
