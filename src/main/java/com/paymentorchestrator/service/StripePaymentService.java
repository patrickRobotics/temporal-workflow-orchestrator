package com.paymentorchestrator.service;

import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import com.paymentorchestrator.enums.PaymentState;
import com.paymentorchestrator.exception.InsufficientFundsException;
import com.paymentorchestrator.exception.PaymentException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
@Slf4j
public class StripePaymentService implements PaymentProviderService.PaymentService {

    private final Random random = new Random();

    @Override
    public PaymentResponse authorizePayment(PaymentRequest request) throws PaymentException {
        log.info("Processing Stripe authorization for: {}", request.getPaymentId());

        // Simulate network delay
        simulateNetworkDelay(1000, 3000);

        // Simulate random failures for demonstration
        if (random.nextDouble() < 0.1) { // 10% failure rate
            throw new InsufficientFundsException(request.getPaymentId());
        }

        PaymentResponse response = new PaymentResponse(request.getPaymentId(), PaymentState.AUTHORIZED);
        response.setTransactionId("stripe_auth_" + UUID.randomUUID().toString());
        response.setProvider(request.getProvider());
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency().getCode());
        response.setCustomerId(request.getCustomerId());
        response.setCreatedAt(LocalDateTime.now());
        response.setUpdatedAt(LocalDateTime.now());

        log.info("Stripe authorization successful: {}", request.getPaymentId());
        return response;
    }

    @Override
    public PaymentResponse capturePayment(String paymentId, PaymentRequest request) throws PaymentException {
        log.info("Processing Stripe capture for: {}", paymentId);

        simulateNetworkDelay(500, 2000);

        // Simulate random failures
        if (random.nextDouble() < 0.05) { // 5% failure rate
            throw new PaymentException("Capture failed", paymentId, "STRIPE_CAPTURE_FAILED");
        }

        PaymentResponse response = new PaymentResponse(paymentId, PaymentState.CAPTURED);
        response.setTransactionId("stripe_cap_" + UUID.randomUUID().toString());
        response.setProvider(request.getProvider());
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency().getCode());
        response.setUpdatedAt(LocalDateTime.now());

        log.info("Stripe capture successful: {}", paymentId);
        return response;
    }

    @Override
    public PaymentResponse refundPayment(String paymentId, PaymentRequest request) throws PaymentException {
        log.info("Processing Stripe refund for: {}", paymentId);

        simulateNetworkDelay(1000, 4000);

        // Simulate random failures
        if (random.nextDouble() < 0.08) { // 8% failure rate
            throw new PaymentException("Refund failed", paymentId, "STRIPE_REFUND_FAILED");
        }

        PaymentResponse response = new PaymentResponse(paymentId, PaymentState.REFUNDED);
        response.setTransactionId("stripe_ref_" + UUID.randomUUID().toString());
        response.setProvider(request.getProvider());
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency().getCode());
        response.setUpdatedAt(LocalDateTime.now());

        log.info("Stripe refund successful: {}", paymentId);
        return response;
    }

    private void simulateNetworkDelay(int minMs, int maxMs) {
        try {
            int delay = random.nextInt(maxMs - minMs) + minMs;
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
