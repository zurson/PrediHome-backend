package com.predihome.server.prediction_model

import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

@Target(AnnotationTarget.FIELD, AnnotationTarget.VALUE_PARAMETER)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [CityValidator::class])
annotation class ValidCity(
    val message: String = "Invalid city",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)
