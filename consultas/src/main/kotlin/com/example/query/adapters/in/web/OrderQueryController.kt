package com.example.query.adapters.`in`.web

import com.example.query.projection.OrderSummaryRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/orders")
class OrderQueryController(
    private val repository: OrderSummaryRepository
) {
    @GetMapping("/{id}")
    fun getOrderById(@PathVariable id: String) = repository.findById(id)
}