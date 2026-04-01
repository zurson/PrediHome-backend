package com.predihome.server.prediction_model

import com.predihome.server.prediction_model.parameters.ModelParameters
import org.pmml4s.model.Model
import org.springframework.core.io.DefaultResourceLoader
import org.springframework.core.io.Resource
import org.springframework.core.io.ResourceLoader
import java.io.FileNotFoundException
import java.io.IOException
import java.io.InputStream
import java.util.*

open class PredictionModel(filename: String) {

    protected val resourceLoader: ResourceLoader = DefaultResourceLoader()
    protected val model: Model

    init {
        model = Model.fromInputStream(getInputStream(filename))
    }

    @Throws(IOException::class)
    private fun getInputStream(filename: String): InputStream {
        val resource: Resource = resourceLoader.getResource("classpath:/$filename")
        if (!resource.exists()) throw FileNotFoundException("$filename not found")
        return resource.inputStream
    }

    private fun printEachParameter(values: Map<String, Double>) {
        values.forEach { (key, value) -> println("$key: $value") }
    }

    private fun predictedValue(values: Map<String, Double>): Double {
        val valuesMap = Arrays.stream(model.inputNames())
            .map { key: String ->
                values[key]
            }
            .toArray()

        val result = model.predict<Any>(valuesMap)
        return result[0] as Double
    }

    fun predict(modelParameters: ModelParameters): Double {
        return predictedValue(modelParameters.getParameters())
    }
}