package com.ecommerce.orderservice.dto;

import com.ecommerce.orderservice.model.OrderEntity;
import com.ecommerce.orderservice.model.OrderItemEntity;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderDetailResponse {
    private OrderEntity order;
    private List<OrderItemEntity> items;
}

