package com.ecommerce.orderservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;
import jakarta.validation.constraints.NotBlank;

@Data
public class CheckoutRequest {
    @NotBlank private String currency;
    @NotBlank private String gateway;

    @NotBlank private String deliveryAddressLine1;
    @NotBlank private String city;
    @NotBlank private String state;
    @NotBlank private String zip;

    @NotEmpty
    @Valid
    private List<OrderItemRequest> items;
}
