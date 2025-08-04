package com.android.weatherapp

import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString

class WeatherRepository(
    private val api: WeatherApi,
    private val storage: PlatformStorage
) {
    suspend fun getWeather(city: String): WeatherData {
        val result = api.fetchWeather(city)
        storage.save("cached", Json.encodeToString(result))
        return result
    }

    fun getCachedWeather(): WeatherData? {
        val raw = storage.load("cached") ?: return null
        return Json.decodeFromString(raw)
    }
}
