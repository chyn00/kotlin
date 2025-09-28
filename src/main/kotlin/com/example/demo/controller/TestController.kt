package com.example.demo.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class TestController {

    @GetMapping("/hello")
    fun hello(@RequestParam name: String): String {

        val names = mutableListOf("john", "jane", "david")

        return "안녕 $name, ${names.joinToString(", ")} 만나서 반가워!"
    }


}