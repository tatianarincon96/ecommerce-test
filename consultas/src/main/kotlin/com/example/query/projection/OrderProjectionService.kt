package com.example.query.projection

import com.example.query.adapters.`in`.kafka.OrderCreatedEvent
import org.springframework.stereotype.Service

@Service
class OrderProjectionService(
    private val repository: OrderSummaryRepository
) {
    fun createOrderSummary(event: OrderCreatedEvent) {
        val summary = OrderSummary(
            orderId = event.orderId,
            customerId = event.customerId,
            productId = event.productId
        )
        repository.save(summary)
    }
}