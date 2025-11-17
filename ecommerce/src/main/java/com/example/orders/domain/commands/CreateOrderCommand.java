package com.example.orders.domain.commands;

import lombok.Getter;

@Getter
public class CreateOrderCommand {
    private String orderId;
    private String productId;
    private String customerId;

    public CreateOrderCommand() {}

    public CreateOrderCommand(String orderId, String productId, String customerId) {
        this.orderId = orderId;
        this.productId = productId;
        this.customerId = customerId;
    }
}
