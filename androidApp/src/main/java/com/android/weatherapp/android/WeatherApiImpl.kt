package com.android.weatherapp.android

import com.android.weatherapp.WeatherApi
import com.android.weatherapp.WeatherData
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.*

class WeatherApiImpl(
    private val client: HttpClient,
    private val apiKey: String // Injected from outside
) : WeatherApi {
    override suspend fun fetchWeather(city: String): WeatherData {
        val response: HttpResponse = client.get("https://api.weatherapi.com/v1/current.json") {
            url {
                parameters.append("key", apiKey)
                parameters.append("q", city)
            }
        }
        return response.body()
    }
}
