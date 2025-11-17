package com.example.query.projection

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OrderSummaryRepository : JpaRepository<OrderSummary, String>