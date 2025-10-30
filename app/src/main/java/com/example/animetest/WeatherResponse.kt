package com.example.animetest

data class WeatherResponse(
    val product: String? = null,
    val init: String? = null,
    val dataseries: List<DataSeries> = emptyList()
)

data class DataSeries(
    val timepoint: Int? = null,
    val cloudcover: Int? = null,
    val temp2m: Int? = null,
    val weather: String? = null
)