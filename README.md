# Order Service

A microservice responsible for managing orders in the e-commerce system. It handles order creation, checkout process,
and order management.

## Features

- Order checkout process
- Order history retrieval
- Order details viewing
- JWT-based authentication

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Jakarta EE
- Lombok

## Database Schema

### Orders Table

- id (String, Primary Key)
- userId (Long)
- userEmail (String)
- totalAmount (Double)
- currency (String)
- status (Enum)
- deliveryAddressLine1 (String)
- deliveryCity (String)
- deliveryState (String)
- deliveryZip (String)
- createdAt (Timestamp)
- updatedAt (Timestamp)

### Order Items Table

- id (Long, Primary Key)
- orderId (String)
- productId (Long)
- name (String)
- unitPrice (Double)
- quantity (Integer)

## API Endpoints

### Checkout Order

- **POST** `/orders/checkout`
- **Headers:** Authorization (Bearer token)
- **Request Body:** CheckoutRequest
- **Response:** CheckoutResponse

### Get User's Orders

- **GET** `/orders`
- **Headers:** Authorization (Bearer token)
- **Response:** List<OrderSummaryResponse>

### Get Order Details

- **GET** `/orders/{orderId}`
- **Headers:** Authorization (Bearer token)
- **Response:** OrderDetailResponse

## Authentication

All endpoints require JWT authentication using Bearer token in the Authorization header.

## Setup and Installation

1. Clone the repository
2. Configure application.properties with your database settings
3. Build the project: `mvn clean install`
4. Run the application: `mvn spring-boot:run`
