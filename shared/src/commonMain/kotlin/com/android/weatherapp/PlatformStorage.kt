package com.android.weatherapp

expect class PlatformStorage {
    fun save(key: String, value: String)
    fun load(key: String): String?
}
