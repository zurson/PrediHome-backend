package com.predihome.server.statistics

import com.google.cloud.firestore.Firestore
import com.google.firebase.cloud.FirestoreClient
import com.predihome.server.prediction_model.parameters.CityParameter
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import java.util.concurrent.atomic.AtomicReference

@Service
class StatisticsService {

    private val cityStatisticsCache = AtomicReference<Map<String, Long>>()

    init {
        refreshCityStatistics()
    }

    fun getCityStatistics(): Map<String, Long> {
        return cityStatisticsCache.get() ?: CityParameter.entries.associate { it.getName() to 0L }
    }

    @Scheduled(fixedRate = 7200000)
    fun refreshCityStatistics() {
        try {
            val db: Firestore = FirestoreClient.getFirestore()
            val cityCounts = mutableMapOf<String, Long>()

            for (city in CityParameter.entries) {
                val cityName = city.getName()

                val querySnapshot = db.collection("prediction_history")
                    .whereEqualTo("city", cityName.lowercase())
                    .get()
                    .get()

                cityCounts[cityName] = querySnapshot.size().toLong()
            }

            cityCounts["time"] = System.currentTimeMillis()

            cityStatisticsCache.set(cityCounts)
            println("City statistics updated successfully: $cityCounts")
        } catch (e: Exception) {
            println("Failed to refresh city statistics: ${e.message}")
        }
    }

}