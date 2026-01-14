package com.ecommerce.orderservice.messaging;

import lombok.Data;

@Data
public class SendEmailDto {
    private String from;
    private String to;
    private String subject;
    private String body;
}
