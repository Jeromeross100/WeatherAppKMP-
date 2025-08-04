package com.android.weatherapp

import platform.Foundation.NSUserDefaults

actual open class PlatformStorage {
    private val defaults = NSUserDefaults.standardUserDefaults()

    actual fun save(key: String, value: String) {
        defaults.setObject(value, forKey = key)
    }

    actual fun load(key: String): String? = defaults.stringForKey(key)
}

actual fun getPlatform(): Platform {
    TODO("Not yet implemented")
}