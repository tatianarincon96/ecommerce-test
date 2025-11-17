package com.example.orders.adapters.in.web;

import com.example.orders.domain.commands.CreateOrderCommand;
import com.example.orders.domain.commands.ShipOrderCommand;
import lombok.Getter;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/orders")
public class OrderCommandController {

    private final CommandGateway commandGateway;

    // Inyecta el CommandGateway de Axon
    public OrderCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public String createOrder(@RequestBody CreateOrderDTO dto) {
        String orderId = UUID.randomUUID().toString();

        // 1. Crea el Comando
        CreateOrderCommand command = new CreateOrderCommand(
                orderId,
                dto.getProductId(),
                dto.getCustomerId()
        );

        // 2. Envía el comando al bus de Axon
        commandGateway.sendAndWait(command);
        return "Pedido creado: " + orderId;
    }

    @PostMapping("/{orderId}/ship")
    public CompletableFuture<Void> shipOrder(@PathVariable String orderId) {
        // Crea el comando ShipOrderCommand apuntando al agregado específico
        ShipOrderCommand command = new ShipOrderCommand(orderId);

        // Envía el comando. Esto ejecutará el manejador en tu OrderAggregate.
        return commandGateway.send(command);
    }

    // (DTO)
    private static class CreateOrderDTO {
        @Getter
        public String productId;
        @Getter
        public String customerId;
    }
}