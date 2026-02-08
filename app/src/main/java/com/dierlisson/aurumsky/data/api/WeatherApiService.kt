package com.dierlisson.aurumsky.data.api

import com.dierlisson.aurumsky.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {

    @GET("current.json")
    suspend fun getWeather(
        @Query("q") query: String,
        @Query("key") apiKey: String,
        @Query("lang") lang: String = "pt"
    ): WeatherResponse
}