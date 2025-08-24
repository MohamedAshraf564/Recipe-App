package com.example.theproject.ui.favourite

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.theproject.R
import com.example.theproject.data.local.AppDatabase
import kotlinx.coroutines.launch


class FavouriteFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FavouriteAdapter
    private lateinit var db: AppDatabase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_favourite, container, false)
        recyclerView = view.findViewById(R.id.favRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = FavouriteAdapter(emptyList())
        recyclerView.adapter = adapter

        db = Room.databaseBuilder(
            requireContext(),
            AppDatabase::class.java,
            "meal_db"
        ).build()


        db.favoriteMealDao().getAllFavorites().observe(viewLifecycleOwner) { meals ->
            adapter.updateMeals(meals)
        }

        return view
    }
}
