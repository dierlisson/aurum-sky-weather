package com.dierlisson.aurumsky.data.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("name") val cityName: String,
    @SerializedName("main") val main: MainData,
    @SerializedName("weather") val weather: List<WeatherData>,
    @SerializedName("sys") val sys: SysData
)

data class MainData(
    @SerializedName("temp") val temp: Double,
    @SerializedName("humidity") val humidity: Int
)

data class WeatherData(
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String
)

data class SysData(
    @SerializedName("country") val country: String
)