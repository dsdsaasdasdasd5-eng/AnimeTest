package com.example.animetest

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AnimeListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_anime_list)

        setupBackButton()
        setupRecyclerView()
    }

    private fun setupBackButton() {
        val backButton: Button = findViewById(R.id.backButton)
        backButton.setOnClickListener {
            finish() // Возврат к главному экрану
        }
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        val animeList = listOf(
            Anime("Attack on Titan", "Борьба с титанами", 9.0, 75),
            Anime("Demon Slayer", "Охотник на демонов", 8.7, 26),
            Anime("My Hero Academia", "Супергеройская академия", 8.4, 113),
            Anime("One Piece", "Поиск сокровища", 8.6, 1085),
            Anime("Naruto", "Стать лидером деревни", 8.3, 220)
        )

        val adapter = AnimeAdapter(animeList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}