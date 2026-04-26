package com.fooddelivery.orderservice;

public class RestaurantAvailabilityRequest {
    private String itemId;
    private String itemName;
    private int requestedQuantity;

    public RestaurantAvailabilityRequest(String itemId, String itemName, int requestedQuantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.requestedQuantity = requestedQuantity;
    }

    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public int getRequestedQuantity() { return requestedQuantity; }
}
