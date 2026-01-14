package com.ecommerce.orderservice.messaging;

import com.ecommerce.orderservice.model.OrderEntity;
import com.ecommerce.orderservice.model.OrderStatus;
import com.ecommerce.orderservice.repository.OrderRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class PaymentStatusConsumer {
    private final ObjectMapper objectMapper;
    private final OrderRepository orderRepository;
    private final EmailProducer emailProducer;

    @KafkaListener(topics = "${payment.kafka.topic:payment-status-topic}", groupId = "${spring.kafka.consumer.group-id:orderService}")

    public void sendEmail(String payload){
        try{
            PaymentStatusEvent event = objectMapper.readValue(payload, PaymentStatusEvent.class);

            OrderEntity order = orderRepository.findById(event.getOrderId())
                    .orElseThrow(() -> new IllegalArgumentException("Order not found: " + event.getOrderId()));

            if("SUCCESS".equalsIgnoreCase(event.getStatus())){
                order.setStatus(OrderStatus.PAID);
                order.setUpdatedAt(Instant.now());
                orderRepository.save(order);

                SendEmailDto dto = new SendEmailDto();
                dto.setFrom("arvind.kumar@test.com");
                dto.setTo(order.getUserEmail());
                dto.setSubject("Order Confirmation: " + order.getId());
                dto.setBody("Your order has been confirmed. Total amount: " + order.getTotalAmount() + " " + order.getCurrency());
                emailProducer.send(dto);
            } else if("FAILED".equalsIgnoreCase(event.getStatus())){
                order.setStatus(OrderStatus.FAILED);
                order.setUpdatedAt(Instant.now());
                orderRepository.save(order);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }

}
