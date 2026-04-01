package com.predihome.server.prediction_model.parameters

enum class CityParameter : Parameter {
    WROCLAW,
    POZNAN,
    GDANSK,
    KATOWICE,
    LODZ,
    BYDGOSZCZ,
    CZESTOCHOWA,
    SZCZECIN,
    GDYNIA,
    WARSZAWA,
    LUBLIN,
    KRAKOW,
    RZESZOW,
    RADOM,
    BIALYSTOK;

    override fun getName(): String = name.lowercase()

    companion object {
        fun getFromString(cityName: String): CityParameter {
            return valueOf(cityName.uppercase())
        }
    }
}