package com.ecommerce.orderservice.services;

import com.ecommerce.orderservice.dto.*;

import java.util.List;

public interface OrderService {
    CheckoutResponse checkout(String bearer, CheckoutRequest checkoutRequest);
    List<OrderSummaryResponse> myOrders(String bearer);
    OrderDetailResponse getOrder(String bearer, String orderId);

}
