package com.payment;

import java.util.List;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class Order {
    private Long id;
    private List<OrderItemEvent> product;
    private int quantity;

    public Order() {}

    public Order(Long id, List<OrderItemEvent> product, int quantity) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
    }

    public Long getId() { return id; }
    public List<OrderItemEvent> getProduct() { return product; }
    public int getQuantity() { return quantity; }

    public void setId(Long id) { this.id = id; }
    public void setProduct(List<OrderItemEvent> product) { this.product = product; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
