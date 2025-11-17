package com.example.orders.adapters.out.events;

import com.example.orders.domain.events.OrderCreatedEvent;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@ProcessingGroup("kafka-publisher") // ¡Esto CREA el procesador!
@Component("myKafkaEventPublisher")
public class KafkaEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    // Inyecta el KafkaTemplate y el topic desde application.properties
    public KafkaEventPublisher(KafkaTemplate<String, Object> kafkaTemplate,
                               @Value("${axon.kafka.producer.default-topic}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    // Escucha todos los eventos
    @EventHandler
    public void on(Object event) {
        // Filtra si no quieres enviar todos los eventos
        if (!(event instanceof OrderCreatedEvent)) {
             return;
        }

        System.out.println(">>> PUBLICANDO EN KAFKA topic [" + topic + "]: " + event.getClass().getSimpleName());
        // Envía al topic "order-events"
        kafkaTemplate.send(topic, event);
    }
}