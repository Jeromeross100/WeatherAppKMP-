package com.android.weatherapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform