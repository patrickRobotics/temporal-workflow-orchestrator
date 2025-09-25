package com.paymentorchestrator.service;

import com.paymentorchestrator.dto.PaymentRequest;
import com.paymentorchestrator.dto.PaymentResponse;
import com.paymentorchestrator.enums.PaymentProvider;
import com.paymentorchestrator.exception.PaymentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class PaymentProviderService {
    private final Map<PaymentProvider, PaymentService> paymentServices;

    @Autowired
    public PaymentProviderService(StripePaymentService stripeService,
                                  PayPalPaymentService paypalService) {
        this.paymentServices = Map.of(
                PaymentProvider.STRIPE, stripeService,
                PaymentProvider.PAYPAL, paypalService
        );
    }

    public PaymentResponse authorizePayment(PaymentRequest request) throws PaymentException {
        PaymentService service = getPaymentService(request.getProvider());
        return service.authorizePayment(request);
    }

    public PaymentResponse capturePayment(String paymentId, PaymentRequest request) throws PaymentException {
        PaymentService service = getPaymentService(request.getProvider());
        return service.capturePayment(paymentId, request);
    }

    public PaymentResponse refundPayment(String paymentId, PaymentRequest request) throws PaymentException {
        PaymentService service = getPaymentService(request.getProvider());
        return service.refundPayment(paymentId, request);
    }

    private PaymentService getPaymentService(PaymentProvider provider) throws PaymentException {
        PaymentService service = paymentServices.get(provider);
        if (service == null) {
            throw new PaymentException("Unsupported payment provider: " + provider,
                    null, "UNSUPPORTED_PROVIDER");
        }
        return service;
    }

    public interface PaymentService {
        PaymentResponse authorizePayment(PaymentRequest request) throws PaymentException;
        PaymentResponse capturePayment(String paymentId, PaymentRequest request) throws PaymentException;
        PaymentResponse refundPayment(String paymentId, PaymentRequest request) throws PaymentException;
    }
}
