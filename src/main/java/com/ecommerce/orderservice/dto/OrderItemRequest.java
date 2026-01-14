package com.ecommerce.orderservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequest {
    @NotNull
    private Long productId;

    @NotNull
    private String name;

    @NotNull
    private Double unitPrice;

    @NotNull
    @Min(1)
    private Integer quantity;
}
