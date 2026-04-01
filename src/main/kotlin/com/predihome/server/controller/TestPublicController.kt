package com.predihome.server.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/public")
class TestPublicController {

    @GetMapping("/test")
    fun test(): String {
        return "Hello, this message comes from public endpoint!"
    }

}