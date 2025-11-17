package com.example.query.projection

import jakarta.persistence.Entity
import jakarta.persistence.Id

@Entity
data class OrderSummary(
    @Id val orderId: String,
    val customerId: String,
    val productId: String,
    var status: String = "PENDING"
)