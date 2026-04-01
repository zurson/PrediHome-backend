package com.predihome.server.prediction_model

import com.google.cloud.Timestamp
import com.google.cloud.firestore.Firestore
import com.google.firebase.auth.FirebaseToken
import com.google.firebase.cloud.FirestoreClient
import com.predihome.server.prediction_model.parameters.CityParameter
import com.predihome.server.prediction_model.parameters.DetailedParameter
import com.predihome.server.prediction_model.parameters.ModelParameters
import jakarta.validation.ConstraintViolationException
import jakarta.validation.Validation
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import java.io.IOException
import kotlin.math.ceil

@Service
class ModelService {
    private lateinit var predictionModel: PredictionModel


    init {
        initializePredictionModel()
    }


    private fun initializePredictionModel() {
        try {

            println("initializePredictionModel: Loading model..")
            predictionModel = PredictionModel("reg_flex-rent.pmml")
            println("initializePredictionModel: Model loaded!")
        } catch (ignored: IOException) {
            ignored.printStackTrace()
            System.err.println("Unable to load model")
            //                System.exit(0);
        }

    }

    fun getPredictedValue(modelRequest: ModelRequest): Int {
        val modelParameters: ModelParameters = prepareParameters(modelRequest)
        val predictedPrice = predictionModel.predict(modelParameters)

        return ceil(predictedPrice).toInt()
    }


    fun savePredictionToHistory(modelRequest: ModelRequest, price: Int) {

        val authentication = SecurityContextHolder.getContext().authentication

        if (authentication == null || !authentication.isAuthenticated) {
            println("savePredictionToHistory: invalid authentication")
            return
        }

        val firebaseToken = authentication.principal as FirebaseToken

        putIntoDatabase(firebaseToken, modelRequest, price)
    }

    private fun putIntoDatabase(firebaseToken: FirebaseToken, modelRequest: ModelRequest, price: Int) {
        val db: Firestore = FirestoreClient.getFirestore()

        val history = hashMapOf(
            // generowane przez backend
            "uid" to firebaseToken.uid,
            "predictionDate" to Timestamp.now(),
            "price" to price,

            // brane z mapy
            "city" to modelRequest.city.lowercase(),
            "longitude" to modelRequest.longitude,
            "latitude" to modelRequest.latitude,

            // wymagane
            "squareMeters" to modelRequest.squareMeters,
            "centreDistance" to modelRequest.centreDistance,
            "floorCount" to modelRequest.floorCount,
            "rooms" to modelRequest.rooms,

            // opcjonalne
            "kindergartenDistance" to modelRequest.kindergartenDistance,
            "restaurantDistance" to modelRequest.restaurantDistance,
            "collegeDistance" to modelRequest.collegeDistance,
            "postOfficeDistance" to modelRequest.postOfficeDistance,
            "clinicDistance" to modelRequest.clinicDistance,
            "schoolDistance" to modelRequest.schoolDistance,
            "pharmacyDistance" to modelRequest.pharmacyDistance,
            "poiCount" to modelRequest.poiCount
        )
        db.collection("prediction_history").add(history as Map<String, Any>)
        println("Added to db: $history")
    }


    fun predictAndSaveToHistory(modelRequest: ModelRequest): ResponseEntity<Int> {
        try {
            val predictedValue = getPredictedValue(modelRequest)
            savePredictionToHistory(modelRequest, predictedValue)

            return ResponseEntity(predictedValue, HttpStatus.OK)
        } catch (e: Exception) {
            e.printStackTrace()
            return ResponseEntity(HttpStatus.INTERNAL_SERVER_ERROR)
        }
    }


    private fun prepareParameters(modelRequest: ModelRequest): ModelParameters {
        return getBigModelParameters(modelRequest)
    }


    private fun getSmallModelParameters(modelRequest: ModelRequest): ModelParameters {
        val modelParameters: ModelParameters = ModelParameters()

        modelParameters.putParameter(CityParameter.getFromString(modelRequest.city), 1.0)
        modelParameters.putParameter(DetailedParameter.SQUARE_METERS, modelRequest.squareMeters)
        modelParameters.putParameter(DetailedParameter.LONGITUDE, modelRequest.longitude)
        modelParameters.putParameter(DetailedParameter.LATITUDE, modelRequest.latitude)

        return modelParameters
    }


    private fun getMediumModelParameters(modelRequest: ModelRequest): ModelParameters {
        val modelParameters: ModelParameters = getSmallModelParameters(modelRequest)

        modelParameters.putParameter(DetailedParameter.CENTRE_DISTANCE, modelRequest.centreDistance)
        modelParameters.putParameter(DetailedParameter.FLOOR_COUNT, modelRequest.floorCount.toDouble())
        modelParameters.putParameter(DetailedParameter.ROOMS, modelRequest.rooms.toDouble())

        return modelParameters
    }


    private fun getBigModelParameters(modelRequest: ModelRequest): ModelParameters {
        val modelParameters: ModelParameters = getMediumModelParameters(modelRequest)

        modelParameters.putParameter(DetailedParameter.KINDER_GARDEN_DISTANCE, modelRequest.kindergartenDistance)
        modelParameters.putParameter(DetailedParameter.RESTAURANT_DISTANCE, modelRequest.restaurantDistance)
        modelParameters.putParameter(DetailedParameter.COLLEGE_DISTANCE, modelRequest.collegeDistance)
        modelParameters.putParameter(DetailedParameter.POST_OFFICE_DISTANCE, modelRequest.postOfficeDistance)
        modelParameters.putParameter(DetailedParameter.CLINIC_DISTANCE, modelRequest.clinicDistance)
        modelParameters.putParameter(DetailedParameter.SCHOOL_DISTANCE, modelRequest.schoolDistance)
        modelParameters.putParameter(DetailedParameter.PHARMACY_DISTANCE, modelRequest.pharmacyDistance)
        modelParameters.putParameter(DetailedParameter.POI_COUNT, modelRequest.poiCount.toDouble())

        return modelParameters
    }


    private fun validateModelRequest(modelRequest: ModelRequest) {
        val violations =
            Validation.buildDefaultValidatorFactory().validator.validate(modelRequest)

        if (violations.isNotEmpty()) throw ConstraintViolationException(violations)
    }
}