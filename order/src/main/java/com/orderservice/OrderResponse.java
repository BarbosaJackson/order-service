package com.order;

import io.micronaut.serde.annotation.Serdeable;
import java.util.List;
import java.util.stream.Collectors;

@Serdeable
public class OrderResponse {
    private Long id;
    private List<OrderItemResponse> items;

    public OrderResponse(Order order) {
        this.id = order.getId();
        this.items = order.getItems().stream()
                          .map(OrderItemResponse::new)
                          .collect(Collectors.toList());
    }

    public Long getId() { return id; }
    public List<OrderItemResponse> getItems() { return items; }
}
