package com.example.orders.domain;

import com.example.orders.domain.commands.CreateOrderCommand;
import com.example.orders.domain.commands.ShipOrderCommand;
import com.example.orders.domain.events.OrderCreatedEvent;
import com.example.orders.domain.events.OrderShippedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private String orderId;
    private boolean orderConfirmed;

    // Constructor vacío requerido por Axon
    protected OrderAggregate() {}

    // --- Comando de Creación ---
    @CommandHandler
    public OrderAggregate(CreateOrderCommand cmd) {
        // Validación de lógica de negocio (ej. cmd.getPrice() > 0)

        OrderCreatedEvent event = new OrderCreatedEvent(cmd.getOrderId(), cmd.getProductId(), cmd.getCustomerId());
        // Si todo está bien, publicamos un evento
        apply(event);
    }

    // --- Comando de Envío ---
    @CommandHandler
    public void handle(ShipOrderCommand cmd) {
        if (orderConfirmed) {
            apply(new OrderShippedEvent(cmd.getOrderId()));
        } else {
            throw new IllegalStateException("No se puede enviar un pedido no confirmado");
        }
    }

    // --- Manejador de Evento (Actualiza el estado interno) ---
    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.orderId = event.getOrderId();
        this.orderConfirmed = true; // Simulación de confirmación
    }

    @EventSourcingHandler
    public void on(OrderShippedEvent event) {
        this.orderId = event.getOrderId();
        System.out.println("Status: SHIPPED");
        // Lógica de estado (ej. this.status = "SHIPPED")
    }
}
