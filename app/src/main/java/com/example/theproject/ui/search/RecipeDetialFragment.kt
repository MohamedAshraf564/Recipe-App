package com.example.theproject.ui.search

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.theproject.R
import com.example.theproject.Search.Meal
import com.example.theproject.Search.Retrofit
import com.example.theproject.data.local.FavoriteViewModel
import com.example.theproject.data.local.entity.FavoriteMeal
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import kotlinx.coroutines.launch


class RecipeDetialFragment : Fragment() {
    private lateinit var ivMealDetail: ImageView
    private lateinit var tvMealTitle: TextView
    private lateinit var tvMealInstructions: TextView
    private lateinit var btnAddToFavorites: Button
    private lateinit var youtubePlayerView: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
    private lateinit var viewModel: FavoriteViewModel
    private var currentMeal: Meal? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_recipe_detial, container, false)
        ivMealDetail = view.findViewById(R.id.ivMealDetail)
        tvMealTitle = view.findViewById(R.id.tvMealTitle)
        tvMealInstructions = view.findViewById(R.id.tvMealInstructions)
        btnAddToFavorites = view.findViewById(R.id.btnAddToFavorites)
        youtubePlayerView = view.findViewById(R.id.youtubePlayerView)
        return view
    }
    @SuppressLint("SetTextI18n")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = FavoriteViewModel.create(requireContext())
        val mealId = arguments?.getString("mealId")
        if (mealId != null) {
            lifecycleScope.launch {
                runCatching {
                    Retrofit.api.getMealById(mealId)
                }.onSuccess { response ->
                    if (response.isSuccessful) {
                        val meal = response.body()?.meals?.firstOrNull()
                        meal?.let {
                            tvMealTitle.text = it.strMeal
                            tvMealInstructions.text = it.strInstructions
                            meal.strYoutube.let { url ->
                                val videoId = url.substringAfter("v=")
                                youtubePlayerView.addYouTubePlayerListener(object :
                                    AbstractYouTubePlayerListener() {
                                    override fun onReady(youTubePlayer: YouTubePlayer) {
                                        youTubePlayer.cueVideo(videoId, 0f)
                                    }
                                })
                            }
                        } ?: run {
                            tvMealTitle.text = "Meal not found"
                        }
                    }
                }.onFailure { e ->
                    tvMealTitle.text = "Error loading meal"
                }
            }
        }


        btnAddToFavorites.setOnClickListener {
            currentMeal?.let {
                val favorite = FavoriteMeal(
                    idMeal = it.idMeal,
                    strMeal = it.strMeal,
                    strMealThumb = it.strMealThumb
                )
                viewModel.addFavorite(favorite)
                Toast.makeText(requireContext(), "Added to Favorites", Toast.LENGTH_SHORT).show()
            }
            }
       }
    private fun showMealDetails(meal: Meal) {
        view?.findViewById<TextView>(R.id.tvMealTitle)?.text = meal.strMeal
        view?.findViewById<TextView>(R.id.tvMealInstructions)?.text = meal.strInstructions
        Glide.with(requireContext())
            .load(meal.strMealThumb)
            .into(view?.findViewById(R.id.ivMealDetail))
    }


}