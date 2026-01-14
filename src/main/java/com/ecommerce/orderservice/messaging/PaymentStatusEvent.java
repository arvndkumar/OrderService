package com.ecommerce.orderservice.messaging;

import lombok.Data;

import java.time.Instant;

@Data
public class PaymentStatusEvent {
    private String orderId;
    private String transactionId;
    private String gatewayPaymentId;
    private String status;
    private String gateway;
    private Long amountMinor;
    private String currency;
    private Instant createdAt;
}
