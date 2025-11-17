package com.example.orders.domain.commands;

import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
public class ShipOrderCommand {
    @TargetAggregateIdentifier
    private String orderId;

    public ShipOrderCommand() {}

    public ShipOrderCommand(String orderId) {
        this.orderId = orderId;
    }

}