package com.paymentorchestrator.activities;

import com.paymentorchestrator.dto.PaymentResponse;
import io.temporal.activity.Activity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationActivitiesImpl implements NotificationActivities{

    @Override
    public void sendPaymentNotification(PaymentResponse response) {
        log.info("Sending payment notification: {} - {}", response.getPaymentId(), response.getState());

        Activity.getExecutionContext().heartbeat("Sending notification");

        // Simulate notification sending
        try {
            Thread.sleep(1000); // Simulate network call
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("Payment notification sent: {}", response.getPaymentId());
    }

    @Override
    public void sendWebhookNotification(PaymentResponse response, String webhookUrl) {
        log.info("Sending webhook notification: {} to {}", response.getPaymentId(), webhookUrl);

        Activity.getExecutionContext().heartbeat("Sending webhook");

        // Simulate webhook call
        try {
            Thread.sleep(2000); // Simulate HTTP call
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("Webhook notification sent: {}", response.getPaymentId());
    }
}
