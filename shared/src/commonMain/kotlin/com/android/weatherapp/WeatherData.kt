package com.android.weatherapp

import kotlinx.serialization.Serializable

data class WeatherData(

    @Serializable
    val city: String,
    val temperature: Double,
    val description: String
)

