package com.ecommerce.orderservice.model;

public enum OrderStatus {
    CREATED,
    PAYMENT_PENDING,
    PAID,
    FAILED,
    SHIPPED,
    DELIVERED
}
