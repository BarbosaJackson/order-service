package com.order;

import com.product.Product;
import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class OrderItemResponse {
    private Long productId;
    private String productName;
    private int quantity;

    public OrderItemResponse(OrderItem item) {
        Product product = item.getProduct();
        this.productId = product.getId();
        this.productName = product.getName();
        this.quantity = item.getQuantity();
    }

    public Long getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
}
