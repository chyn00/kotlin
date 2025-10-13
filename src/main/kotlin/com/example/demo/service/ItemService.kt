package com.example.demo.service

import com.example.demo.controller.item.model.ItemResponseDto
import org.springframework.stereotype.Service
import java.math.BigDecimal

@Service
class ItemService {
    fun getItem(itemCode: String): ItemResponseDto {

        return ItemResponseDto(
            id = 1L,
            code = itemCode,
            name = "테스트 상품",
            content = "임시 설명입니다.",
            price = BigDecimal("10000")
        )
    }
}