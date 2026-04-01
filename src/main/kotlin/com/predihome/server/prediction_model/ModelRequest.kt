package com.predihome.server.prediction_model

import jakarta.validation.constraints.*
import kotlin.Double
import kotlin.Int

data class ModelRequest(

    @field:NotBlank(message = "City cannot be null or blank")
    @field:ValidCity
    var city: String = "",

    @field:NotNull(message = "Square meters cannot be null")
    @field:Positive(message = "Square meters must be positive")
    var squareMeters: Double = 1.0,

    @field:NotNull(message = "Longitude cannot be null")
    @field:Min(value = -180, message = "Longitude must be between -180 and 180")
    @field:Max(value = 180, message = "Longitude must be between -180 and 180")
    var longitude: Double = 0.0,

    @field:NotNull(message = "Latitude cannot be null")
    @field:Min(value = -90, message = "Latitude must be between -90 and 90")
    @field:Max(value = 90, message = "Latitude must be between -90 and 90")
    var latitude: Double = 0.0,

    @field:NotNull(message = "Centre distance cannot be null")
    @field:PositiveOrZero(message = "Centre distance must be zero or positive")
    var centreDistance: Double = 0.0,

    @field:NotNull(message = "Floor count cannot be null")
    @field:Min(value = 1, message = "Floor count must be at least 1")
    var floorCount: Int = 1,

    @field:NotNull(message = "Rooms count cannot be null")
    @field:Min(value = 1, message = "Rooms count must be at least 1")
    var rooms: Int = 1,

    @field:NotNull(message = "Kindergarten distance cannot be null")
    @field:PositiveOrZero(message = "Kindergarten distance must be zero or positive")
    var kindergartenDistance: Double = 0.0,

    @field:NotNull(message = "Restaurant distance cannot be null")
    @field:PositiveOrZero(message = "Restaurant distance must be zero or positive")
    var restaurantDistance: Double = 0.0,

    @field:NotNull(message = "College distance cannot be null")
    @field:PositiveOrZero(message = "College distance must be zero or positive")
    var collegeDistance: Double = 0.0,

    @field:NotNull(message = "Post office distance cannot be null")
    @field:PositiveOrZero(message = "Post office distance must be zero or positive")
    var postOfficeDistance: Double = 0.0,

    @field:NotNull(message = "Clinic distance cannot be null")
    @field:PositiveOrZero(message = "Clinic distance must be zero or positive")
    var clinicDistance: Double = 0.0,

    @field:NotNull(message = "School distance cannot be null")
    @field:PositiveOrZero(message = "School distance must be zero or positive")
    var schoolDistance: Double = 0.0,

    @field:NotNull(message = "Pharmacy distance cannot be null")
    @field:PositiveOrZero(message = "Pharmacy distance must be zero or positive")
    var pharmacyDistance: Double = 0.0,

    @field:NotNull(message = "POI count cannot be null")
    @field:Min(value = 0, message = "POI count must be zero or positive")
    var poiCount: Int = 0

)
