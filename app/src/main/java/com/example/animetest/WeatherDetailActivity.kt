package com.example.animetest

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.Toolbar

class WeatherDetailActivity : AppCompatActivity() {

    private lateinit var toolbar: Toolbar
    private lateinit var weatherIcon: ImageView
    private lateinit var cityTextView: TextView
    private lateinit var dateTextView: TextView
    private lateinit var tempTextView: TextView
    private lateinit var weatherDescTextView: TextView
    private lateinit var minTempTextView: TextView
    private lateinit var maxTempTextView: TextView
    private lateinit var humidityTextView: TextView
    private lateinit var windTextView: TextView
    private lateinit var pressureTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weather_detail)

        initViews()
        setupToolbar()
        displayWeatherData()
    }

    private fun initViews() {
        toolbar = findViewById(R.id.toolbar)
        weatherIcon = findViewById(R.id.weatherIcon)
        cityTextView = findViewById(R.id.cityTextView)
        dateTextView = findViewById(R.id.dateTextView)
        tempTextView = findViewById(R.id.tempTextView)
        weatherDescTextView = findViewById(R.id.weatherDescTextView)
        minTempTextView = findViewById(R.id.minTempTextView)
        maxTempTextView = findViewById(R.id.maxTempTextView)
        humidityTextView = findViewById(R.id.humidityTextView)
        windTextView = findViewById(R.id.windTextView)
        pressureTextView = findViewById(R.id.pressureTextView)
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = getString(R.string.weather_details)

        toolbar.setNavigationOnClickListener {
            finish()
        }
    }

    private fun displayWeatherData() {
        val weatherData = intent.getSerializableExtra("WEATHER_DATA") as? WeatherData

        weatherData?.let {
            cityTextView.text = it.cityName
            dateTextView.text = "${it.dayName}, ${it.date}"
            tempTextView.text = "${it.temperature}°C"
            weatherDescTextView.text = getWeatherDescription(it.weatherCode)
            minTempTextView.text = "${it.minTemperature}°C"
            maxTempTextView.text = "${it.maxTemperature}°C"
            humidityTextView.text = "${it.humidity}%"
            windTextView.text = "${it.windSpeed} км/ч"
            pressureTextView.text = "${it.pressure} hPa"

            weatherIcon.setImageResource(getWeatherIcon(it.weatherCode))
        }
    }

    private fun getWeatherDescription(weatherCode: Int): String {
        return when (weatherCode) {
            0 -> "Ясно"
            in 1..2 -> "Малооблачно"
            in 3..4 -> "Облачно"
            in 45..48 -> "Туман"
            in 51..57 -> "Морось"
            in 61..67 -> "Дождь"
            in 71..77 -> "Снег"
            in 80..82 -> "Ливень"
            in 85..86 -> "Снегопад"
            in 95..99 -> "Гроза"
            else -> "Неизвестно"
        }
    }

    private fun getWeatherIcon(weatherCode: Int): Int {
        return when (weatherCode) {
            0 -> R.drawable.ic_sunny
            in 1..2 -> R.drawable.ic_partly_cloudy
            in 3..4 -> R.drawable.ic_cloudy
            in 45..48 -> R.drawable.ic_fog
            in 51..57 -> R.drawable.ic_drizzle
            in 61..67 -> R.drawable.ic_rain
            in 71..77 -> R.drawable.ic_snow
            in 80..82 -> R.drawable.ic_heavy_rain
            in 85..86 -> R.drawable.ic_snow
            in 95..99 -> R.drawable.ic_thunderstorm
            else -> R.drawable.ic_sunny
        }
    }
}