package com.ecommerce.orderservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequest {
    @NotNull
    private Long productId;


    private String name;


    private Double unitPrice;

    @NotNull
    @Min(1)
    private Integer quantity;
}
