# Online Food Delivery Microservices

This repository contains the first implementation phase of the Online Food Delivery System using Spring Boot.

## Implemented Microservices

1. Restaurant Service
   - Runs on port 8081
   - Exposes an API to check menu item availability

2. Order Service
   - Runs on port 8082
   - Receives order requests
   - Calls Restaurant Service before creating an order

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring WebClient
- Maven
- REST API
- JSON

## How to Run

Run Restaurant Service first:

```bash
cd restaurant-service
mvn spring-boot:run
```

Then run Order Service:

```bash
cd order-service
mvn spring-boot:run
```

## Test Order Service

Send POST request to:

```text
http://localhost:8082/api/orders/create
```

Request body:

```json
{
  "customerId": "C300",
  "itemId": "M101",
  "itemName": "Cheese Burger",
  "quantity": 2
}
```

Expected response:

```json
{
  "orderId": "O9001",
  "customerId": "C300",
  "orderStatus": "CREATED",
  "totalAmount": 17.0,
  "message": "Order created successfully after checking item availability."
}
```
