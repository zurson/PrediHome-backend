package com.predihome.server.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/secure")
class TestSecuredController {

    @GetMapping("/test")
    fun testEndpoint(): String {
        return "Hello, this message comes from secured endpoint!"
    }

}