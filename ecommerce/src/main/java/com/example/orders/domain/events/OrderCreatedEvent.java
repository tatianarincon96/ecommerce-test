package com.example.orders.domain.events;

import lombok.Getter;

@Getter
public class OrderCreatedEvent {
    private String orderId;
    private String productId;
    private String customerId;

    public OrderCreatedEvent() {}

    public OrderCreatedEvent(String orderId, String productId, String customerId) {
        this.orderId = orderId;
        this.productId = productId;
        this.customerId = customerId;
    }
}