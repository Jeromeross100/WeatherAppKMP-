// shared/src/androidMain/kotlin/com/android/weatherapp/PlatformStorage.kt
package com.android.weatherapp

import android.content.Context
import android.content.SharedPreferences

actual class PlatformStorage(private val context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("weather_prefs", Context.MODE_PRIVATE)

    actual fun save(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    actual fun load(key: String): String? {
        return prefs.getString(key, null)
    }
}
