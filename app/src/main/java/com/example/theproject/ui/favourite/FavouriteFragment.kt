package com.example.theproject.ui.favourite
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.navigation.fragment.findNavController
import com.example.theproject.R
import com.example.theproject.viewmodel.FavoriteViewModel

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


        adapter = FavouriteAdapter(
            emptyList(),
            onRemoveClick = { meal ->
                favoriteViewModel.removeFavorite(meal.idMeal)
            },
            onMealClick = { meal ->
                val action = FavouriteFragmentDirections
                    .actionFavoritesFragmentToMealDetailsFragment(meal.idMeal)
                findNavController().navigate(action)
            }
        )

        recyclerView.adapter = adapter


        favoriteViewModel.allFavorites.observe(viewLifecycleOwner) { meals ->
            adapter.updateMeals(meals)
        }

        return view
    }
}
