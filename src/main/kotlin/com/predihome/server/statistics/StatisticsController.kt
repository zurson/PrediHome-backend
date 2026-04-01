package com.predihome.server.statistics

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(path = ["/api/statistics"])
class StatisticsController @Autowired constructor(private val service: StatisticsService){

    @GetMapping
    fun getCityStatistics(): Map<String, Long> {
        return service.getCityStatistics()
    }
}