# Payment workflow orchestrator - Using Temporal Workflows

This is a springboot java application to simulate payment orchestrations making use 
of Temporal workflow framework.


## Features

## Prerequisites
- Postgres db has been used, and you can provision a database and set the credentials in the `application-local.yml`
  - If you prefer in-memory h2 database, change the dependency in the `pom.xml` to switch database engine, and update
  `application-local.yml` configurations.
- You need a Temporal server running - for this experiment I used Temporal cli tool which you can [install](https://learn.temporal.io/getting_started/java/dev_environment/) from here
- Once you have installation working, start the Temporal server 
  ```bash 
  $ temporal server start-dev
  ```
- The Temporal Web UI will be available at http://localhost:8233.

![img.png](img.png)

![img_1.png](img_1.png)
### Running the application

1. Build the application
   ```bash
   # Build the application
   mvn clean package
   ```
2. Run the application using
   ```bash 
   # Run the application using mvn cli 
   $ mvn spring-boot:run
   ```
   Or Run the `PaymentOrchestratorApplication` directly from IDE.
2. Create a payment request.
   ```bash
   # bash
   curl -X POST http://localhost:8080/payment-orchestrator/api/v1/payments \
    -H "Content-Type: application/json" \
    -d '{
    "paymentId": "pay_123456789",
    "amount": 100.00,
    "currency": "USD",
    "paymentMethod": "CREDIT_CARD",
    "provider": "STRIPE",
    "customerId": "cust_123",
    "description": "Test payment",
    "callbackUrl": "https://example.com/webhook"
    }'
   ```
3. Check payment status
   ```bash
   # bash
   curl http://localhost:8080/payment-orchestrator/api/v1/payments/pay_123456789/status
   ```
4. Cancel payment
   ```bash
   #bash
   curl -X POST http://localhost:8080/payment-orchestrator/api/v1/payments/pay_123456789/cancel
   ```
5. Refund a payment
   ```bash
   bash
   curl -X POST http://localhost:8080/payment-orchestrator/api/v1/payments/pay_123456789/refund
   ```

### Simulation failures, retries and other scenarios that microservices exhibit
- You can change workflow behaviors like timeouts, ect in the respective service implementations, e.g. `capturePayment` 
in the `PayPalPaymentService.java` implementation.
- Use workflow options in the PaymentOrchestrationServie to tweak the workflow clients, read more on the options.

### Extending the project
- Todo: Complete Saga pattern by adding compensatory actions, e.g. undo payments, or rolling back transactions in failure scenarios
- 
