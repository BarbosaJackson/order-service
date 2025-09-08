package com.order;

import io.micronaut.serde.annotation.Serdeable;
import java.util.List;

@Serdeable
public class OrderRequest {

    private List<OrderItemRequest> items;

    public OrderRequest() {}

    public OrderRequest(List<OrderItemRequest> items) {
        this.items = items;
    }

    public List<OrderItemRequest> getItems() { return items; }
    public void setItems(List<OrderItemRequest> items) { this.items = items; }
}
