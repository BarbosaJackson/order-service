package com.order;

import java.util.List;
import java.util.stream.Collectors;
import java.io.FileWriter;
import java.io.IOException;

import jakarta.inject.Singleton;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.product.Product;
import com.product.ProductRepository;

@Singleton
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderProducer orderProducer; 
    private static final Logger LOG = LoggerFactory.getLogger(OrderService.class);

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository, OrderProducer orderProducer) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.orderProducer = orderProducer;
    }

    public OrderResponse createOrder(OrderRequest request) {
        Order order = new Order();

        for (OrderItemRequest itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

            if (itemReq.getQuantity() <= 0) {
                throw new IllegalArgumentException("Quantidade deve ser maior que zero");
            }
            if (product.getQuantity() < itemReq.getQuantity()) {
                throw new IllegalArgumentException("Estoque insuficiente para " + product.getName());
            }

            product.setQuantity(product.getQuantity() - itemReq.getQuantity());
            productRepository.update(product);

            OrderItem orderItem = new OrderItem(product, itemReq.getQuantity(), order);
            order.addItem(orderItem);
        }
        Order savedOrder = orderRepository.save(order);
        OrderEvent orderEvent = new OrderEvent(
                savedOrder.getId(),
                savedOrder.getItems().stream()
                        .map(item -> new OrderItemEvent(
                                item.getProduct().getId(),
                                item.getProduct().getName(),
                                item.getQuantity(),
                                item.getProduct().getPrice()
                        ))
                        .collect(Collectors.toList())
        );
        LOG.info("--- Order Event --- {}", savedOrder.toString());
        orderProducer.send(orderEvent);
        return new OrderResponse(savedOrder);
    }

    public List<OrderResponse> findAll() { 
        return orderRepository.findAllWithProducts().stream().map(OrderResponse::new).toList(); 
    }
}
