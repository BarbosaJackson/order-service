package com.order;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class OrderItemEvent {
    private Long productId;
    private String productName;
    private int quantity;
    private double price;

    public OrderItemEvent(OrderItem item) {
        this.productId = item.getProduct().getId();
        this.productName = item.getProduct().getName();
        this.quantity = item.getQuantity();
        this.price = item.getProduct().getPrice();
    }

    public OrderItemEvent(Long productId, String name, int quantity, double price) {
        this.productId = productId;
        this.productName = name;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getProductId() { return this.productId; }
    public String getProductName() { return this.productName; }
    public int getQuantity() {return this.quantity; }
    public double getPrice() { return this.price; }
}