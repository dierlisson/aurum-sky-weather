package com.dierlisson.aurumsky.data.repository

import com.dierlisson.aurumsky.data.api.WeatherApiService
import com.dierlisson.aurumsky.data.model.WeatherResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository(private val apiService: WeatherApiService) {

    // A ViewModel chamará esta função.
    // Usei o Dispatchers.IO para garantir que rode fora da UI Thread, não deixando o app crashar/travar.
    suspend fun getWeather(city: String, apiKey: String): WeatherResponse {
        return withContext(Dispatchers.IO) {
            apiService.getWeather(cityName = city, apiKey = apiKey)
        }
    }
}