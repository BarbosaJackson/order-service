package com.payment;

import org.slf4j.LoggerFactory;

import io.micronaut.configuration.kafka.annotation.KafkaListener;
import io.micronaut.configuration.kafka.annotation.Topic;

import org.slf4j.Logger;

@KafkaListener(groupId = "payment-service")
public class PaymentConsumer {

    private static final Logger LOG = LoggerFactory.getLogger(PaymentConsumer.class);

    @Topic("orders")
    public void receive(OrderEvent orderEvent) {
        LOG.info("💳 Processing payment for order: {}", orderEvent.getId());

        if (orderEvent.getItems() == null || orderEvent.getItems().isEmpty()) {
            LOG.warn("⚠️ Order {} has no items!", orderEvent.getId());
            return;
        }

        for (OrderItemEvent item : orderEvent.getItems()) {
            LOG.info("   - Product: {} | Quantity: {} | Price: {}",
                    item.getProductName(),
                    item.getQuantity(),
                    item.getPrice());
        }

        LOG.info("✅ Finished processing order: {}", orderEvent.getId());
    }
}
