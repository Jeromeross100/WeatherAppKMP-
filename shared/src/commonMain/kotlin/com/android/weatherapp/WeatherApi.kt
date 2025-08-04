package com.android.weatherapp

interface WeatherApi {
    suspend fun fetchWeather(city: String): WeatherData
}
