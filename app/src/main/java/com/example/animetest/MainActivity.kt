package com.example.animetest

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupButtons()
    }

    private fun setupButtons() {
        val animeButton: Button = findViewById(R.id.animeButton)
        val weatherButton: Button = findViewById(R.id.weatherButton)

        animeButton.setOnClickListener {
            // Переход к списку аниме
            val intent = Intent(this, AnimeListActivity::class.java)
            startActivity(intent)
        }

        weatherButton.setOnClickListener {
            // Переход к экрану погоды
            val intent = Intent(this, WeatherActivity::class.java)
            startActivity(intent)
        }
    }
}