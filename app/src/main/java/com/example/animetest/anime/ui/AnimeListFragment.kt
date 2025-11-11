package com.example.animetest.anime.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.animetest.Anime
import com.example.animetest.AnimeAdapter
import com.example.animetest.R

class AnimeListFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.activity_anime_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val backButton: Button = view.findViewById(R.id.backButton)
        backButton.visibility = View.GONE

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerView)
        val animeList = listOf(
            Anime("Attack on Titan", "Борьба с титанами", 9.0, 75),
            Anime("Demon Slayer", "Охотник на демонов", 8.7, 26),
            Anime("My Hero Academia", "Супергеройская академия", 8.4, 113),
            Anime("One Piece", "Поиск сокровища", 8.6, 1085),
            Anime("Naruto", "Стать лидером деревни", 8.3, 220)
        )
        val adapter = AnimeAdapter(animeList)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
    }
}


