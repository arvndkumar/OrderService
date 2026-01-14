package com.ecommerce.orderservice.controller;

import com.ecommerce.orderservice.dto.CheckoutRequest;
import com.ecommerce.orderservice.dto.CheckoutResponse;
import com.ecommerce.orderservice.dto.OrderDetailResponse;
import com.ecommerce.orderservice.dto.OrderSummaryResponse;
import com.ecommerce.orderservice.services.OrderService;
import com.ecommerce.orderservice.util.ApplicationCommons;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final ApplicationCommons applicationCommons;


    @PostMapping("/checkout")
    public ResponseEntity<CheckoutResponse> checkout(
            @RequestHeader("Authorization") String bearer,
            @RequestBody @Valid CheckoutRequest checkoutRequest
            )
    {
        applicationCommons.validateTokenAndGetUser(bearer);
        return ResponseEntity.ok(orderService.checkout(bearer, checkoutRequest));
    }

    @GetMapping
    public ResponseEntity<List<OrderSummaryResponse>> myOrders(
            @RequestHeader("Authorization") String bearer
    ) {
        applicationCommons.validateTokenAndGetUser(bearer);
        return ResponseEntity.ok(orderService.myOrders(bearer));
    }
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDetailResponse> getOrder(
            @RequestHeader("Authorization") String bearer,
            @PathVariable String orderId
    ) {
        applicationCommons.validateTokenAndGetUser(bearer);
        return ResponseEntity.ok(orderService.getOrder(bearer, orderId));
    }
}
