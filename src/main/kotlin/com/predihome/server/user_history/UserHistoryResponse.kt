package com.predihome.server.user_history

import com.google.cloud.Timestamp

data class UserHistoryResponse(
    val uid: String = "",
    val predictionDate: Timestamp? = null,
    val price: Int = 0,
    val city: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val squareMeters: Double = 0.0,
    val centreDistance: Double = 0.0,
    val floorCount: Int = 0,
    val rooms: Int = 0,
    val kindergartenDistance: Double = 0.0,
    val restaurantDistance: Double = 0.0,
    val collegeDistance: Double = 0.0,
    val postOfficeDistance: Double = 0.0,
    val clinicDistance: Double = 0.0,
    val schoolDistance: Double = 0.0,
    val pharmacyDistance: Double = 0.0,
    val poiCount: Int = 0
)