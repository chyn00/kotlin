package com.example.demo.controller.item.controller

import com.example.demo.controller.item.model.ItemResponseDto
import com.example.demo.service.ItemService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class ItemController (
    private val itemService: ItemService
) {

    /** Item 정보를 노출 */
    @GetMapping("/item/{itemCode}")
    fun explainItem(@PathVariable itemCode: String): ItemResponseDto {
        val item = itemService.getItem(itemCode)
        return item;
    }

}