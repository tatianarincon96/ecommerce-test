package com.example.orders.domain.events;

import lombok.Getter;

@Getter
public class OrderShippedEvent {
    private String orderId;

    public OrderShippedEvent() {}

    public OrderShippedEvent(String orderId) {
        this.orderId = orderId;
    }
}