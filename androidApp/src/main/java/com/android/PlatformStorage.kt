package com.android.weatherapp

import android.content.Context
import android.content.SharedPreferences

class PlatformStorage(private val context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("weather_prefs", Context.MODE_PRIVATE)

    fun save(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    fun load(key: String): String? {
        return prefs.getString(key, null)
    }
}
