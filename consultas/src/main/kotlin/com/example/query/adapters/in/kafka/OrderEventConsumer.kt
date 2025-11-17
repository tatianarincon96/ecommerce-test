package com.example.query.adapters.`in`.kafka

import com.example.query.projection.OrderProjectionService
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Component

@Component
class OrderEventConsumer(
    // Inyecta tu lógica de proyección (siguiente paso)
    private val orderProjectionService: OrderProjectionService
) {

    @KafkaListener(topics = ["order-events"], groupId = "default")
    fun handleOrderEvent(event: OrderCreatedEvent) { // Asume que tienes el DTO
        println("Evento de Kafka recibido: ${event}")
        println("Evento de Kafka recibido: ${event.orderId}")

        // Delega a un servicio para actualizar la BBDD de lectura
        orderProjectionService.createOrderSummary(event)
    }
}

// DTO duplicado (en un proyecto real, esto iría en una librería compartida)
data class OrderCreatedEvent(
    val orderId: String,
    val productId: String,
    val customerId: String
)