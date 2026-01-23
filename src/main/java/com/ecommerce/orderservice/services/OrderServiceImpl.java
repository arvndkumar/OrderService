package com.ecommerce.orderservice.services;

import com.ecommerce.orderservice.dto.*;
import com.ecommerce.orderservice.exception.ProductNotFoundException;
import com.ecommerce.orderservice.model.OrderEntity;
import com.ecommerce.orderservice.model.OrderItemEntity;
import com.ecommerce.orderservice.model.OrderStatus;
import com.ecommerce.orderservice.repository.OrderItemRepository;
import com.ecommerce.orderservice.repository.OrderRepository;
import com.ecommerce.orderservice.util.ApplicationCommons;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;
    private final OrderItemRepository orderItemRepository;
    private final ApplicationCommons applicationCommons;

    @Value("${paymentservice.base-url:http://PaymentService}")
    private String paymentServiceBaseUrl;

    @Value("${productservice.base-url:http://ProductService}")
    private String productServiceBaseUrl;

    @Override
    @Transactional
    public CheckoutResponse checkout(String bearer, CheckoutRequest checkoutRequest) {
        UserMeResponse me = applicationCommons.validateTokenAndGetUser(bearer);

        String orderId = UUID.randomUUID().toString();

        for(OrderItemRequest item : checkoutRequest.getItems()){
            ProductResponseDTO product = fetchProduct(item.getProductId(), bearer);
            item.setName(product.getName());
            item.setUnitPrice(product.getPrice());
        }

        double total = checkoutRequest.getItems().stream()
                .mapToDouble(i -> i.getUnitPrice()*i.getQuantity())
                .sum();

        OrderEntity order = OrderEntity.builder()
                .id(orderId)
                .userId(me.getId())
                .totalAmount(total)
                .userEmail(me.getEmail())
                .currency(checkoutRequest.getCurrency())
                .status(OrderStatus.PAYMENT_PENDING)
                .deliveryAddressLine1(checkoutRequest.getDeliveryAddressLine1())
                .deliveryCity(checkoutRequest.getCity())
                .deliveryState(checkoutRequest.getState())
                .deliveryZip(checkoutRequest.getZip())
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();

        orderRepository.save(order);

        for(OrderItemRequest item : checkoutRequest.getItems()){
            orderItemRepository.save(OrderItemEntity.builder()
                    .orderId(orderId)
                    .productId(item.getProductId())
                    .name(item.getName())
                    .unitPrice(item.getUnitPrice())
                    .quantity(item.getQuantity())
                    .build()
            );
        }
        PaymentResponse payment  = initiatePayment(orderId, total, checkoutRequest.getCurrency(), checkoutRequest.getGateway());

        return CheckoutResponse.builder()
                .orderId(orderId)
                .status(order.getStatus().name())
                .totalAmount(total)
                .payment(payment)
                .build();
    }


    @Override
    public  List<OrderSummaryResponse> myOrders(String bearer){
        UserMeResponse me = applicationCommons.validateTokenAndGetUser(bearer);
        return orderRepository.findByUserIdOrderByCreatedAtDesc(me.getId())
                .stream()
                .map(o-> OrderSummaryResponse.builder()
                        .orderId(o.getId())
                        .totalAmount(o.getTotalAmount())
                        .currency(o.getCurrency())
                        .status(o.getStatus())
                        .createdAt(o.getCreatedAt())
                        .build())
                .toList();

    }


    @Override
    public OrderDetailResponse getOrder(String bearer, String orderId) {
        UserMeResponse me = applicationCommons.validateTokenAndGetUser(bearer);
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));

        if (!order.getUserId().equals(me.getId())) {
            throw new IllegalArgumentException("Forbidden: not your order");
        }

        List<OrderItemEntity> items = orderItemRepository.findByOrderId(orderId);
        return OrderDetailResponse.builder()
                .order(order)
                .items(items)
                .build();
    }

    private PaymentResponse initiatePayment(String orderId, double amount, String currency, String gateway){
        PaymentRequest request = new PaymentRequest();
        request.setOrderId(orderId);
        request.setAmount(amount);
        request.setCurrency(currency);
        request.setGateway(gateway);

        ResponseEntity<PaymentResponse> response = restTemplate.postForEntity(
                paymentServiceBaseUrl + "/payments",
                request,
                PaymentResponse.class);

        if(response.getBody() == null){
            throw new IllegalArgumentException("Payment Service returned empty response");
        }
        return response.getBody();
    }

    private ProductResponseDTO fetchProduct(Long productId, String bearer){

        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.AUTHORIZATION, bearer);
        HttpEntity<Void> entity = new HttpEntity<>(headers);


        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                productServiceBaseUrl + "/products/" + productId,
                HttpMethod.GET,
                entity,
                ProductResponseDTO.class
        );

        ProductResponseDTO body = response.getBody();

        if(body == null){
            throw new ProductNotFoundException("Unable to fetch product: "+ productId);
        }
        return body;

    }
}
