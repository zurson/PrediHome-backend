package com.predihome.server.prediction_model.parameters

enum class DetailedParameter(private val parameterName: String) : Parameter {
    SQUARE_METERS("squareMeters"),
    LONGITUDE("longitude"),
    LATITUDE("latitude"),
    CENTRE_DISTANCE("centreDistance"),
    FLOOR_COUNT("floorCount"),
    ROOMS("rooms"),
    KINDER_GARDEN_DISTANCE("kindergartenDistance"),
    RESTAURANT_DISTANCE("restaurantDistance"),
    COLLEGE_DISTANCE("collegeDistance"),
    POST_OFFICE_DISTANCE("postOfficeDistance"),
    CLINIC_DISTANCE("clinicDistance"),
    SCHOOL_DISTANCE("schoolDistance"),
    PHARMACY_DISTANCE("pharmacyDistance"),
    POI_COUNT("poiCount");

    override fun getName(): String = parameterName
}