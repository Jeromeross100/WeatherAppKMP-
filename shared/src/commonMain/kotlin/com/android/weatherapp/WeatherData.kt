// WeatherData.kt
package com.android.weatherapp

import kotlinx.serialization.Serializable

@Serializable
data class WeatherData(
    val location: Location,
    val current: Current
)

@Serializable
data class Location(
    val name: String,
    val region: String,
    val country: String,
    val lat: Double,
    val lon: Double,
    val tz_id: String,
    val localtime_epoch: Long,
    val localtime: String
)

@Serializable
data class Current(
    val last_updated_epoch: Long,
    val last_updated: String,
    val temp_f: Double,
    val temp_c: Double,
    val is_day: Int,
    val condition: Condition,
    val wind_kph: Double,
    val humidity: Int,
    val cloud: Int
)

@Serializable
data class Condition(
    val text: String,
    val icon: String,
    val code: Int
)
