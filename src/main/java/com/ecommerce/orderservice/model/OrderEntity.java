package com.ecommerce.orderservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "orders")
public class OrderEntity {

    @Id
    private String id;

    private Long userId;
    private String userEmail;

    private Double totalAmount;
    private String currency;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String deliveryAddressLine1;
    private String deliveryCity;
    private String deliveryState;
    private String deliveryZip;

    private Instant createdAt;
    private Instant updatedAt;
}

