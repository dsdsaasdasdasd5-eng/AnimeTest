package com.example.animetest.weather.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.animetest.R
import com.example.animetest.WeatherDetailActivity
import com.example.animetest.WeatherAdapter
import com.example.animetest.WeatherData
import com.example.animetest.OpenMeteoResponse
import com.example.animetest.RetrofitClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class WeatherFragment : Fragment() {

    private lateinit var countrySpinner: Spinner
    private lateinit var refreshButton: Button
    private lateinit var weatherRecyclerView: RecyclerView
    private lateinit var currentWeatherTextView: TextView

    private val cities = mapOf(
        "Москва, Россия" to Pair(55.7558, 37.6173),
        "Лондон, Великобритания" to Pair(51.5074, -0.1278),
        "Токио, Япония" to Pair(35.6762, 139.6503),
        "Нью-Йорк, США" to Pair(40.7128, -74.0060),
        "Париж, Франция" to Pair(48.8566, 2.3522),
        "Берлин, Германия" to Pair(52.5200, 13.4050),
        "Пекин, Китай" to Pair(39.9042, 116.4074),
        "Сидней, Австралия" to Pair(-33.8688, 151.2093),
        "Стамбул, Турция" to Pair(41.0082, 28.9784),
        "Дубай, ОАЭ" to Pair(25.2769, 55.2962)
    )

    private lateinit var weatherAdapter: WeatherAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.activity_weather, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        countrySpinner = view.findViewById(R.id.countrySpinner)
        refreshButton = view.findViewById(R.id.refreshButton)
        weatherRecyclerView = view.findViewById(R.id.weatherRecyclerView)
        currentWeatherTextView = view.findViewById(R.id.currentWeatherTextView)

        val toolbar: Toolbar = view.findViewById(R.id.toolbar)
        toolbar.title = getString(R.string.weather_forecast)

        setupSpinner()
        setupRecyclerView()
        setupButtons()
    }

    private fun setupSpinner() {
        val cityNames = cities.keys.toList()
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, cityNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        countrySpinner.adapter = adapter
    }

    private fun setupRecyclerView() {
        weatherAdapter = WeatherAdapter(emptyList()) { weatherData ->
            val intent = Intent(requireContext(), WeatherDetailActivity::class.java)
            intent.putExtra("WEATHER_DATA", weatherData)
            startActivity(intent)
        }
        weatherRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        weatherRecyclerView.adapter = weatherAdapter
    }

    private fun setupButtons() {
        refreshButton.setOnClickListener {
            val selectedCity = countrySpinner.selectedItem as String
            val coordinates = cities[selectedCity]
            if (coordinates != null) {
                fetchWeather(coordinates.first, coordinates.second, selectedCity)
            }
        }
    }

    private fun fetchWeather(latitude: Double, longitude: Double, cityName: String) {
        currentWeatherTextView.text = getString(R.string.loading_weather, cityName)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val weatherData = RetrofitClient.openMeteoApi.getWeather(
                    latitude = latitude,
                    longitude = longitude,
                    current = "temperature_2m,weather_code,relative_humidity_2m,wind_speed_10m,surface_pressure",
                    daily = "weather_code,temperature_2m_max,temperature_2m_min,sunrise,sunset"
                )

                withContext(Dispatchers.Main) {
                    showWeatherResult(weatherData, cityName)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    showErrorResult(e, cityName)
                }
            }
        }
    }

    private fun showWeatherResult(weatherData: OpenMeteoResponse, cityName: String) {
        val current = weatherData.current
        val daily = weatherData.daily

        val currentWeatherText = """
            ${getString(R.string.weather_today, cityName)}
            
            ${getString(R.string.temperature)}: ${current.temperature_2m}°C
            ${getString(R.string.weather_condition)}: ${getWeatherDescription(current.weather_code)}
            ${getString(R.string.humidity)}: ${current.relative_humidity_2m}%
        """.trimIndent()

        currentWeatherTextView.text = currentWeatherText

        val weatherList = mutableListOf<WeatherData>()
        for (i in daily.time.indices) {
            val weatherItem = WeatherData(
                cityName = cityName,
                date = formatDate(daily.time[i]),
                dayName = getDayName(i),
                temperature = daily.temperature_2m_max[i],
                minTemperature = daily.temperature_2m_min[i],
                maxTemperature = daily.temperature_2m_max[i],
                weatherCode = daily.weather_code[i],
                humidity = current.relative_humidity_2m,
                windSpeed = current.wind_speed_10m,
                pressure = current.surface_pressure.toInt(),
                sunrise = if (i < daily.sunrise.size) daily.sunrise[i] else null,
                sunset = if (i < daily.sunset.size) daily.sunset[i] else null
            )
            weatherList.add(weatherItem)
        }

        weatherAdapter = WeatherAdapter(weatherList) { weatherData ->
            val intent = Intent(requireContext(), WeatherDetailActivity::class.java)
            intent.putExtra("WEATHER_DATA", weatherData)
            startActivity(intent)
        }
        weatherRecyclerView.adapter = weatherAdapter
    }

    private fun showErrorResult(e: Exception, cityName: String) {
        val errorMessage = when {
            e.message?.contains("Unable to resolve host") == true ->
                getString(R.string.error_no_internet)
            e.message?.contains("timeout") == true ->
                getString(R.string.error_timeout)
            else ->
                getString(R.string.error_connection)
        }
        currentWeatherTextView.text = "$errorMessage\n\nНе удалось получить данные для $cityName"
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

    private fun formatDate(dateString: String): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val outputFormat = SimpleDateFormat("dd.MM", Locale.getDefault())
            val date = inputFormat.parse(dateString)
            outputFormat.format(date)
        } catch (e: Exception) {
            dateString
        }
    }

    private fun getDayName(dayIndex: Int): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, dayIndex)
        return when (calendar.get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY -> "Понедельник"
            Calendar.TUESDAY -> "Вторник"
            Calendar.WEDNESDAY -> "Среда"
            Calendar.THURSDAY -> "Четверг"
            Calendar.FRIDAY -> "Пятница"
            Calendar.SATURDAY -> "Суббота"
            Calendar.SUNDAY -> "Воскресенье"
            else -> "День"
        }
    }
}


