package com.ecommerce.orderservice.dto;

import com.ecommerce.orderservice.model.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class OrderSummaryResponse {
    private String orderId;
    private Double totalAmount;
    private String currency;
    private OrderStatus status;
    private Instant createdAt;
}

