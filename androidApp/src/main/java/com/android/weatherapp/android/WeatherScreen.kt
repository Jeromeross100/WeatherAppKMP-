package com.android.weatherapp.android

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.weatherapp.WeatherData
import com.android.weatherapp.WeatherRepository
import kotlinx.coroutines.launch

@Composable
fun WeatherScreen(repository: WeatherRepository) {
    val scope = rememberCoroutineScope()

    var city by remember { mutableStateOf("New York") }
    var weather by remember { mutableStateOf<WeatherData?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(city) {
        try {
            weather = repository.getWeather(city)
            error = null
        } catch (e: Exception) {
            error = e.localizedMessage ?: "Unknown error"
        }
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text("Enter City") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            scope.launch {
                try {
                    weather = repository.getWeather(city)
                    error = null
                } catch (e: Exception) {
                    error = e.localizedMessage ?: "Error"
                }
            }
        }) {
            Text("Get Weather")
        }

        Spacer(modifier = Modifier.height(24.dp))

        weather?.let {
            Text("City: ${it.location.name}")
            Text("Region: ${it.location.region}, ${it.location.country}")
            Text("Temp: ${it.current.temp_c} °C")
            Text("Condition: ${it.current.condition.text}")
        }

        error?.let {
            Text("Error: $it", color = MaterialTheme.colorScheme.error)
        }
    }
}
