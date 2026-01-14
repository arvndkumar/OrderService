package com.ecommerce.orderservice.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private String orderId;
    private Double amount;
    private String currency;
    private String gateway;
}