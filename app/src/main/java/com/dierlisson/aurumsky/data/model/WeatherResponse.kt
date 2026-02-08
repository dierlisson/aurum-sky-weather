package com.dierlisson.aurumsky.data.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("location") val location: Location,
    @SerializedName("current") val current: Current
)

data class Location(
    @SerializedName("name") val name: String,
    @SerializedName("country") val country: String
)

data class Current(
    @SerializedName("temp_c") val tempC: Double,
    @SerializedName("humidity") val humidity: Int,
    @SerializedName("condition") val condition: Condition
)

data class Condition(
    @SerializedName("text") val text: String,
    @SerializedName("icon") val icon: String
)