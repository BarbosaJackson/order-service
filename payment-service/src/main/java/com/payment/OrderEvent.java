package com.payment;

import io.micronaut.serde.annotation.Serdeable;
import java.util.List;

@Serdeable
public class OrderEvent {
    private String id;
    private List<OrderItemEvent> items;

    public OrderEvent() {}

    public OrderEvent(String id, List<OrderItemEvent> items) {
        this.id = id;
        this.items = items;
    }

    public String getId() {
        return id;
    }

    public List<OrderItemEvent> getItems() {
        return items;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setItems(List<OrderItemEvent> items) {
        this.items = items;
    }
}
