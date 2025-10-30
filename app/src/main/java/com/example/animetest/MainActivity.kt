package com.example.animetest

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.animetest.calculator.presentation.ui.CalculatorActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupButtons()
    }

    private fun setupButtons() {
        val animeButton: Button = findViewById(R.id.animeButton)
        val weatherButton: Button = findViewById(R.id.weatherButton)
        val calculatorButton: Button = findViewById(R.id.calculatorButton) // ДОБАВЬ ЭТУ СТРОКУ

        animeButton.setOnClickListener {
            val intent = Intent(this, AnimeListActivity::class.java)
            startActivity(intent)
        }


        weatherButton.setOnClickListener {
            val intent = Intent(this, WeatherActivity::class.java)
            startActivity(intent)
        }

        // ДОБАВЬ ЭТОТ БЛОК
        calculatorButton.setOnClickListener {
            val intent = Intent(this, CalculatorActivity::class.java)
            startActivity(intent)
        }
    }
}