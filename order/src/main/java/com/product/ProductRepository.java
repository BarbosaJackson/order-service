package com.product;

import java.util.List;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.jpa.repository.JpaRepository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByName(String name);
    List<Product> findByPriceBetween(double min, double max);
    List<Product> findByQuantityGreaterThan(int quantity);

}