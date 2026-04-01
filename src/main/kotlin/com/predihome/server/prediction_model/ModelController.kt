package com.predihome.server.prediction_model

import jakarta.validation.Valid
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Validated
@RestController
@RequestMapping(path = ["/api/model"])
class ModelController @Autowired constructor(private val modelService: ModelService) {

    @PostMapping(path = ["/prediction"])
    fun getPredictedValueBig(@Valid @RequestBody modelRequest: ModelRequest?): ResponseEntity<Int> {
        return modelService.predictAndSaveToHistory(modelRequest!!)
    }
}