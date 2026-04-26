package com.fooddelivery.restaurantservice;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    @PostMapping("/check-availability")
    public AvailabilityResponse checkAvailability(@RequestBody MenuItemRequest request) {
        int availableQuantity = 15;
        double unitPrice = 8.50;
        boolean available = request.getRequestedQuantity() <= availableQuantity;

        return new AvailabilityResponse(
                request.getItemId(),
                request.getItemName(),
                available,
                availableQuantity,
                unitPrice
        );
    }
}
