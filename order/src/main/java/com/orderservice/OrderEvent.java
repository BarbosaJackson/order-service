package com.order;

import java.util.List;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class OrderEvent {
    private Long id;
    private List<OrderItemEvent> items;

    public OrderEvent(Order order) {
        this.id = order.getId();
        this.items = order.getItems().stream()
                          .map(OrderItemEvent::new)
                          .toList();
    }

    public OrderEvent(Long id, List<OrderItemEvent> items) {
        this.id = id;
        this.items = items;
    }

    public Long getId() { return this.id; }
    public List<OrderItemEvent> getItems() { return this.items; }
}