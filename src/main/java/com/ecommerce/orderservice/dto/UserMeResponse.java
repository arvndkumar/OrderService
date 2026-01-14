package com.ecommerce.orderservice.dto;

import lombok.Data;

@Data
public class UserMeResponse {
    private Long id;
    private String email;
    private String name;
}