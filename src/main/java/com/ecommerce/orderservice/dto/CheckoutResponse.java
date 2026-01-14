package com.ecommerce.orderservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CheckoutResponse {
    private String orderId;
    private String status;
    private Double totalAmount;
    private PaymentResponse payment;
}
