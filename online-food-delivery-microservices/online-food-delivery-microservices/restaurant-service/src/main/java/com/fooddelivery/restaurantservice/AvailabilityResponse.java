package com.fooddelivery.restaurantservice;

public class AvailabilityResponse {
    private String itemId;
    private String itemName;
    private boolean available;
    private int availableQuantity;
    private double unitPrice;

    public AvailabilityResponse(String itemId, String itemName, boolean available, int availableQuantity, double unitPrice) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.available = available;
        this.availableQuantity = availableQuantity;
        this.unitPrice = unitPrice;
    }

    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public boolean isAvailable() { return available; }
    public int getAvailableQuantity() { return availableQuantity; }
    public double getUnitPrice() { return unitPrice; }
}
