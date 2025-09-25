package com.paymentorchestrator.service;

import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import com.paymentorchestrator.enums.PaymentState;
import com.paymentorchestrator.exception.PaymentException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
@Slf4j
public class PayPalPaymentService implements PaymentProviderService.PaymentService {

    private final Random random = new Random();
    @Override
    public PaymentResponse authorizePayment(PaymentRequest request) throws PaymentException {
        log.info("Processing PayPal authorization for: {}", request.getPaymentId());

        simulateNetworkDelay(1500, 4000);

        if (random.nextDouble() < 0.12) { // 12% failure rate
            throw new PaymentException("PayPal authorization declined",
                    request.getPaymentId(), "PAYPAL_AUTH_DECLINED");
        }

        PaymentResponse response = new PaymentResponse(request.getPaymentId(), PaymentState.AUTHORIZED);
        response.setTransactionId("paypal_auth_" + UUID.randomUUID().toString());
        response.setProvider(request.getProvider());
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency().getCode());
        response.setCustomerId(request.getCustomerId());
        response.setCreatedAt(LocalDateTime.now());
        response.setUpdatedAt(LocalDateTime.now());

        log.info("PayPal authorization successful: {}", request.getPaymentId());
        return response;
    }

    @Override
    public PaymentResponse capturePayment(String paymentId, PaymentRequest request) throws PaymentException {
        log.info("Processing PayPal capture for: {}", paymentId);

        simulateNetworkDelay(800, 2500);

        if (random.nextDouble() < 0.07) { // 7% failure rate
            throw new PaymentException("PayPal capture failed", paymentId, "PAYPAL_CAPTURE_FAILED");
        }

        PaymentResponse response = new PaymentResponse(paymentId, PaymentState.CAPTURED);
        response.setTransactionId("paypal_cap_" + UUID.randomUUID().toString());
        response.setProvider(request.getProvider());
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency().getCode());
        response.setUpdatedAt(LocalDateTime.now());

        log.info("PayPal capture successful: {}", paymentId);
        return response;
    }

    @Override
    public PaymentResponse refundPayment(String paymentId, PaymentRequest request) throws PaymentException {
        log.info("Processing PayPal refund for: {}", paymentId);

        simulateNetworkDelay(2000, 5000);

        if (random.nextDouble() < 0.10) { // 10% failure rate
            throw new PaymentException("PayPal refund failed", paymentId, "PAYPAL_REFUND_FAILED");
        }

        PaymentResponse response = new PaymentResponse(paymentId, PaymentState.REFUNDED);
        response.setTransactionId("paypal_ref_" + UUID.randomUUID().toString());
        response.setProvider(request.getProvider());
        response.setAmount(request.getAmount());
        response.setCurrency(request.getCurrency().getCode());
        response.setUpdatedAt(LocalDateTime.now());

        log.info("PayPal refund successful: {}", paymentId);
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
