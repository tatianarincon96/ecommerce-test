package com.example.orders.adapters.out.messaging;

import com.example.orders.domain.events.OrderShippedEvent;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@ProcessingGroup("rabbitmq-publisher")
@Component
public class RabbitMqEventPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final String EXCHANGE_NAME = "orders-exchange";

    public RabbitMqEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Escucha eventos del bus de Axon
    @EventHandler
    public void on(OrderShippedEvent event) {
        // Publica SÓLO este evento en RabbitMQ
        System.out.println("Publicando OrderShippedEvent en RabbitMQ...");
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, "order.shipped", event);
    }
}