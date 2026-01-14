package com.ecommerce.orderservice.dto;

import lombok.Data;

@Data
public class PaymentResponse {
    private String paymentId;
    private String clientSecret;
    private String gateway;
}
