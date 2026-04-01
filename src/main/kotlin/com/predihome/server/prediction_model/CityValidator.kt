package com.predihome.server.prediction_model

import com.predihome.server.prediction_model.parameters.CityParameter
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext
import java.util.*

class CityValidator : ConstraintValidator<ValidCity?, String?> {
    private lateinit var acceptedValues: Set<String>

    override fun initialize(constraintAnnotation: ValidCity?) {
        acceptedValues = CityParameter.entries
            .map { it.getName() }
            .toSet()
    }

    override fun isValid(value: String?, context: ConstraintValidatorContext): Boolean {
        return value != null && acceptedValues.contains(value.lowercase(Locale.getDefault()))
    }
}