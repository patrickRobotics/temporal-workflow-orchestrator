package com.paymentorchestrator.activities;

import com.paymentorchestrator.dto.PaymentResponse;
import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface NotificationActivities {
    @ActivityMethod
    void sendPaymentNotification(PaymentResponse response);

    @ActivityMethod
    void sendWebhookNotification(PaymentResponse response, String webhookUrl);
}
