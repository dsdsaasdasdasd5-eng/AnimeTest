package com.example.animetest

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class WeatherAdapter(
    private val weatherList: List<WeatherData>,
    private val onItemClick: (WeatherData) -> Unit
) : RecyclerView.Adapter<WeatherAdapter.WeatherViewHolder>() {

    class WeatherViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dayTextView: TextView = itemView.findViewById(R.id.dayTextView)
        val dateTextView: TextView = itemView.findViewById(R.id.dateTextView)
        val tempTextView: TextView = itemView.findViewById(R.id.tempTextView)
        val weatherIcon: ImageView = itemView.findViewById(R.id.weatherIcon)
        val weatherDescTextView: TextView = itemView.findViewById(R.id.weatherDescTextView)
        val cardView: View = itemView.findViewById(R.id.weatherCard)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeatherViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_weather, parent, false)
        return WeatherViewHolder(view)
    }

    override fun onBindViewHolder(holder: WeatherViewHolder, position: Int) {
        val weather = weatherList[position]

        holder.dayTextView.text = weather.dayName
        holder.dateTextView.text = weather.date
        holder.tempTextView.text = "${weather.temperature}°C"
        holder.weatherDescTextView.text = getWeatherDescription(weather.weatherCode)

        // Установка иконки погоды
        holder.weatherIcon.setImageResource(getWeatherIcon(weather.weatherCode))

        // Изменение цвета карточки в зависимости от температуры
        val cardColor = getTemperatureColor(weather.temperature)
        holder.cardView.setBackgroundColor(cardColor)

        // Обработчик клика
        holder.itemView.setOnClickListener {
            onItemClick(weather)
        }
    }

    override fun getItemCount(): Int = weatherList.size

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

    private fun getTemperatureColor(temperature: Double): Int {
        return when {
            temperature >= 30 -> Color.parseColor("#FFFF6B35")
            temperature >= 25 -> Color.parseColor("#FFFFA726")
            temperature >= 20 -> Color.parseColor("#FFFFD54F")
            temperature >= 15 -> Color.parseColor("#FFAED581")
            temperature >= 10 -> Color.parseColor("#FF4FC3F7")
            temperature >= 5 -> Color.parseColor("#FF29B6F6")
            temperature >= 0 -> Color.parseColor("#FF0288D1")
            else -> Color.parseColor("#FF01579B")
        }
    }
}