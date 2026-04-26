package com.fooddelivery.orderservice;

public class OrderResponse {
    private String orderId;
    private String customerId;
    private String orderStatus;
    private double totalAmount;
    private String message;

    public OrderResponse(String orderId, String customerId, String orderStatus, double totalAmount, String message) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.orderStatus = orderStatus;
        this.totalAmount = totalAmount;
        this.message = message;
    }

    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public String getOrderStatus() { return orderStatus; }
    public double getTotalAmount() { return totalAmount; }
    public String getMessage() { return message; }
}
