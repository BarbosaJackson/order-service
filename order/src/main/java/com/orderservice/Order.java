package com.order;

import java.util.ArrayList;
import java.util.List;

import com.product.Product;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.persistence.*;



@Serdeable
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();;

    public Order() {}

    public Long getId() { 
        return id; 
    }
    public List<OrderItem> getItems() { 
        return items; 
    }
    public void setId(Long id) {
        this.id = id; 
    }
    public void addItem(OrderItem item) { 
        this.items.add(item);
    }
    public void removeItem(OrderItem item) { 
        this.items.remove(item);
        item.setOrder(null);
    }

    public String toString() {
        String result = "{id: " + id + ", products: [";
        double totalValue = 0;
        for(OrderItem item : this.getItems()) {
            if (totalValue > 0) {
                result += ", ";
            }
            result += item.toString();
            totalValue += item.getProduct().getPrice();
        }
        result += "]Total Value: " + totalValue + "}";
        return result;
    }
}
