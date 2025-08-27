package com.example.theproject.ui.favourite

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.theproject.R
import com.example.theproject.data.local.FavoriteViewModel

class FavouriteFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: FavouriteAdapter
    private lateinit var favoriteViewModel: FavoriteViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_favourite, container, false)
        recyclerView = view.findViewById(R.id.favRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        favoriteViewModel = FavoriteViewModel.create(requireContext())

        adapter = FavouriteAdapter(emptyList()) { meal ->
            favoriteViewModel.removeFavorite(meal.idMeal)
        }

        recyclerView.adapter = adapter

        favoriteViewModel.allFavorites.observe(viewLifecycleOwner) { meals ->
            adapter.updateMeals(meals)
        }

        return view
    }
}
