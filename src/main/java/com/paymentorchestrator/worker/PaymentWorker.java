package com.paymentorchestrator.worker;

import com.paymentorchestrator.activities.NotificationActivitiesImpl;
import com.paymentorchestrator.activities.PaymentActivitiesImpl;
import com.paymentorchestrator.config.TemporalConfig;
import com.paymentorchestrator.workflow.PaymentWorkflowImpl;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PaymentWorker {
    private final WorkerFactory workerFactory;
    private final PaymentActivitiesImpl paymentActivities;
    private final NotificationActivitiesImpl notificationActivities;
    private Worker worker;

    @Autowired
    public PaymentWorker(WorkerFactory workerFactory,
                         PaymentActivitiesImpl paymentActivities,
                         NotificationActivitiesImpl notificationActivities) {
        this.workerFactory = workerFactory;
        this.paymentActivities = paymentActivities;
        this.notificationActivities = notificationActivities;
    }

    @PostConstruct
    public void init() {
        log.info("Initializing Payment Worker");

        // Create worker from factory
        worker = workerFactory.newWorker(TemporalConfig.PAYMENT_TASK_QUEUE);

        // Register workflow implementations
        worker.registerWorkflowImplementationTypes(PaymentWorkflowImpl.class);

        // Register activity implementations
        worker.registerActivitiesImplementations(paymentActivities, notificationActivities);

        // Start the worker factory (this starts all workers)
        workerFactory.start();

        log.info("Payment Worker started successfully");
    }

    @PreDestroy
    public void shutdown() {
        log.info("Shutting down Payment Worker");
        if (workerFactory != null) {
            workerFactory.shutdown();
            log.info("WorkerFactory shutdown completed");
        }
    }
}
