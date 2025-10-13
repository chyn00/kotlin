package com.example.demo.controller.item.model

import java.math.BigDecimal

data class ItemResponseDto(
    val id: Long,
    val code: String,
    val name: String,
    val content: String,
    val price: BigDecimal
)
