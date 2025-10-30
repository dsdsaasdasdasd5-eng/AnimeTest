package com.example.animetest

import retrofit2.http.GET
import retrofit2.http.Query

interface AlternativeWeatherApi {
    @GET("data/2.5/weather")
    suspend fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String = "demo_key", // Бесплатный ключ для теста
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "ru"
    ): AlternativeWeatherResponse
}

data class AlternativeWeatherResponse(
    val name: String,
    val main: Main,
    val weather: List<Weather>,
    val sys: Sys
)

data class Main(
    val temp: Double,
    val humidity: Int
)

data class Weather(
    val main: String,
    val description: String
)

data class Sys(
    val country: String
)