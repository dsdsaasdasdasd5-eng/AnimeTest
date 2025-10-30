package com.example.animetest

import java.io.Serializable

data class WeatherData(
    val cityName: String,
    val date: String,
    val dayName: String,
    val temperature: Double,
    val minTemperature: Double,
    val maxTemperature: Double,
    val weatherCode: Int,
    val humidity: Int,
    val windSpeed: Double,
    val pressure: Int,
    val sunrise: String? = null,
    val sunset: String? = null
) : Serializable