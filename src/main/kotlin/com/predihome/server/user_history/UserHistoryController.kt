package com.predihome.server.user_history

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(path = ["/api/history"])
class UserHistoryController @Autowired constructor(private val service: UserHistoryService) {

    @GetMapping
    fun getUserHistory(
        @RequestParam page: Int = 1,
        @RequestParam pageSize: Int = 10
    ): ResponseEntity<List<UserHistoryResponse>> {
        return service.getUserQueryHistory(page, pageSize)
    }
}