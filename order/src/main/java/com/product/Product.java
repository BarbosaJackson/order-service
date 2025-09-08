package com.product;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.persistence.*;

@Serdeable
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name, description;
    private double price;
    private int quantity;

    public Product() {}

    public Product(
        String name, 
        String description,
        int quantity, 
        double price
        ) {
            this.name = name;
            this.description = description;
            this.quantity = quantity;
            this.price = price;
    }
    
    public String get_data() {
        return String.format("Product{id=%d, name='%s', description='%s', price=%.2f, quantity=%d}", 
            id, name, description, price, quantity);
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
