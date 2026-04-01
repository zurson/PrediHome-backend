package com.predihome.server.prediction_model.parameters

import java.util.*

class ModelParameters {
    private val parameters: MutableMap<String, Double> = HashMap()


    init {
        fillParameters()
    }


    private fun fillParameters() {
        Arrays.stream(DetailedParameter.entries.toTypedArray()).forEach { detailedParameter -> putParameter(detailedParameter, 0.0) }
        Arrays.stream(CityParameter.entries.toTypedArray()).forEach { cityParameter -> putParameter(cityParameter, 0.0) }
    }


    fun putParameter(parameter: Parameter, value: Double) {
        parameters[parameter.getName()] = value
    }


    fun getParameters(): Map<String, Double> {
        return parameters
    }
}