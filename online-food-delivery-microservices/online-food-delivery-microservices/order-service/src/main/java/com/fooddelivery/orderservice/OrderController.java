package com.fooddelivery.orderservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final WebClient webClient;

    @Value("${restaurant.service.url}")
    private String restaurantServiceUrl;

    public OrderController(WebClient webClient) {
        this.webClient = webClient;
    }

    @PostMapping("/create")
    public OrderResponse createOrder(@RequestBody OrderRequest orderRequest) {

        RestaurantAvailabilityRequest availabilityRequest = new RestaurantAvailabilityRequest(
                orderRequest.getItemId(),
                orderRequest.getItemName(),
                orderRequest.getQuantity()
        );

        AvailabilityResponse availabilityResponse = webClient.post()
                .uri(restaurantServiceUrl + "/api/restaurants/check-availability")
                .bodyValue(availabilityRequest)
                .retrieve()
                .bodyToMono(AvailabilityResponse.class)
                .block();

        if (availabilityResponse != null && availabilityResponse.isAvailable()) {
            double totalAmount = availabilityResponse.getUnitPrice() * orderRequest.getQuantity();
            return new OrderResponse(
                    "O9001",
                    orderRequest.getCustomerId(),
                    "CREATED",
                    totalAmount,
                    "Order created successfully after checking item availability."
            );
        }

        return new OrderResponse(
                "O9001",
                orderRequest.getCustomerId(),
                "REJECTED",
                0.0,
                "Order rejected because the requested item is not available."
        );
    }
}
