package com.example.animetest

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.*

class WeatherActivity : AppCompatActivity() {

    private lateinit var countrySpinner: Spinner
    private lateinit var refreshButton: Button
    private lateinit var weatherTextView: TextView
    private lateinit var backButton: Button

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weather)

        initViews()
        setupSpinner()
        setupButtons()
    }

    private fun initViews() {
        countrySpinner = findViewById(R.id.countrySpinner)
        refreshButton = findViewById(R.id.refreshButton)
        weatherTextView = findViewById(R.id.weatherTextView)
        backButton = findViewById(R.id.backButton)
    }

    private fun setupSpinner() {
        val cityNames = cities.keys.toList()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, cityNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        countrySpinner.adapter = adapter
    }

    private fun setupButtons() {
        refreshButton.setOnClickListener {
            val selectedCity = countrySpinner.selectedItem as String
            val coordinates = cities[selectedCity]

            if (coordinates != null) {
                fetchWeather(coordinates.first, coordinates.second, selectedCity)
            }
        }

        backButton.setOnClickListener {
            finish()
        }
    }

    private fun fetchWeather(latitude: Double, longitude: Double, cityName: String) {
        weatherTextView.text = "🔄 Загрузка погоды для $cityName..."

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val weatherData = RetrofitClient.openMeteoApi.getWeather(
                    latitude = latitude,
                    longitude = longitude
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
            🌤️ Погода в $cityName СЕГОДНЯ:
            
            🌡️ Температура: ${current.temperature_2m}°C
            ☁️ Облачность: ${current.cloud_cover}%
            🌈 Погода: ${getWeatherDescription(current.weather_code)}
        """.trimIndent()

        // Прогноз на неделю
        val weeklyForecast = buildString {
            append("\n\n📅 ПРОГНОЗ НА НЕДЕЛЮ:\n")
            append("=" * 30)

            for (i in daily.time.indices) {
                val date = formatDate(daily.time[i])
                val dayName = getDayName(i)
                val maxTemp = daily.temperature_2m_max[i]
                val minTemp = daily.temperature_2m_min[i]
                val weatherCode = daily.weather_code[i]
                val weatherDesc = getWeatherDescription(weatherCode)

                append("\n\n$dayName, $date")
                append("\n🌡️  ${minTemp}°C - ${maxTemp}°C")
                append("\n🌈 $weatherDesc")

                if (i < daily.time.size - 1) {
                    append("\n" + "-" * 25)
                }
            }
        }

        weatherTextView.text = currentWeatherText + weeklyForecast
    }

    private fun showErrorResult(e: Exception, cityName: String) {
        val errorMessage = when {
            e.message?.contains("Unable to resolve host") == true ->
                "❌ Нет интернет-соединения"
            e.message?.contains("timeout") == true ->
                "⏰ Таймаут соединения"
            else ->
                "❌ Ошибка подключения"
        }

        val weatherText = """
            $errorMessage
            
            Не удалось получить данные для $cityName
        """.trimIndent()

        weatherTextView.text = weatherText
    }

    private fun getWeatherDescription(weatherCode: Int): String {
        return when (weatherCode) {
            0 -> "☀️ Ясно"
            in 1..2 -> "⛅ Малооблачно"
            in 3..4 -> "☁️ Облачно"
            in 45..48 -> "🌫️ Туман"
            in 51..57 -> "🌧️ Морось"
            in 61..67 -> "🌧️ Дождь"
            in 71..77 -> "❄️ Снег"
            in 80..82 -> "🌦️ Ливень"
            in 85..86 -> "❄️ Снегопад"
            in 95..99 -> "⛈️ Гроза"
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
            Calendar.MONDAY -> "Пн"
            Calendar.TUESDAY -> "Вт"
            Calendar.WEDNESDAY -> "Ср"
            Calendar.THURSDAY -> "Чт"
            Calendar.FRIDAY -> "Пт"
            Calendar.SATURDAY -> "Сб"
            Calendar.SUNDAY -> "Вс"
            else -> "День"
        }
    }

    // Вспомогательная функция для повторения строк
    private operator fun String.times(n: Int): String {
        return StringBuilder().apply {
            repeat(n) { append(this@times) }
        }.toString()
    }
}