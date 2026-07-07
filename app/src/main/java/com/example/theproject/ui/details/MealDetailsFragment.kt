package com.example.theproject.ui.details

import android.app.AlertDialog
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.theproject.R
import com.example.theproject.data.local.entity.FavoriteMeal
import com.example.theproject.ui.details.MealDetails.Meal
import com.example.theproject.viewmodel.FavoriteViewModel
import com.example.theproject.viewmodel.MealDetailsViewModel
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
import kotlinx.coroutines.launch

class MealDetailsFragment : Fragment() {

    private lateinit var recyclerIngredients: RecyclerView
    private lateinit var ingredientsAdapter: IngredientsAdapter
    private lateinit var mealImageView: ImageView
    private lateinit var mealNameText: TextView
    private lateinit var mealInstructionsText: TextView
    private lateinit var btnFavorite: ImageButton
    private lateinit var btnToggleInstructions: TextView
    private lateinit var youtubePlayerView: YouTubePlayerView
    private var isExpanded = false
    private var isFavorite = false

    private lateinit var favoriteViewModel: FavoriteViewModel
    private lateinit var viewModel: MealDetailsViewModel
    private var currentMeal: Meal? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_meal_details, container, false)

        mealImageView = view.findViewById(R.id.mealImage)
        mealNameText = view.findViewById(R.id.mealName)
        mealInstructionsText = view.findViewById(R.id.mealInstructions)
        recyclerIngredients = view.findViewById(R.id.recyclerIngredients)
        btnFavorite = view.findViewById(R.id.btnFavorite)
        btnToggleInstructions = view.findViewById(R.id.btnToggleInstructions)
        youtubePlayerView = view.findViewById(R.id.youtubePlayerView)
        lifecycle.addObserver(youtubePlayerView)

        ingredientsAdapter = IngredientsAdapter(emptyList())
        recyclerIngredients.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        recyclerIngredients.adapter = ingredientsAdapter


        favoriteViewModel = FavoriteViewModel.create(requireContext())
        viewModel = ViewModelProvider(this, MealDetailsViewModel.Factory(requireContext()))
            .get(MealDetailsViewModel::class.java)

        val mealId = arguments?.getString("mealId") ?: ""
        if (mealId.isNotEmpty()) {
            viewModel.fetchMealDetails(mealId)


            lifecycleScope.launch {
                favoriteViewModel.allFavorites.observe(viewLifecycleOwner) { favorites ->
                    isFavorite = favorites.any { it.idMeal == mealId }
                    updateFavoriteIcon()
                }
            }
        }


        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.mealDetails.collect { meal ->
                    meal?.let {
                        currentMeal = it
                        updateUI(it)
                    }
                }
            }
        }



        btnFavorite.setOnClickListener {
            currentMeal?.let { meal ->
                if (isFavorite) {

                    AlertDialog.Builder(requireContext())
                        .setTitle("Delete Meal")
                        .setMessage("Are you sure you want to remove this meal from favorites?")
                        .setPositiveButton("Yes") { _, _ ->

                            favoriteViewModel.removeFavorite(meal.idMeal ?: "")
                            Toast.makeText(requireContext(), "Removed from favorites", Toast.LENGTH_SHORT).show()
                            isFavorite = false
                            updateFavoriteIcon()
                        }
                        .setNegativeButton("No", null)
                        .show()
                } else {

                    val favoriteMeal = FavoriteMeal(
                        idMeal = meal.idMeal ?: "",
                        strMeal = meal.strMeal ?: "",
                        strMealThumb = meal.strMealThumb ?: ""
                    )
                    favoriteViewModel.addFavorite(favoriteMeal)
                    Toast.makeText(requireContext(), "Added to favorites", Toast.LENGTH_SHORT).show()
                    isFavorite = true
                    updateFavoriteIcon()
                }
            }
        }



        btnToggleInstructions.setOnClickListener {
            if (isExpanded) {
                mealInstructionsText.maxLines = 4
                mealInstructionsText.ellipsize = TextUtils.TruncateAt.END
                btnToggleInstructions.text = "Show More"
            } else {
                mealInstructionsText.maxLines = Int.MAX_VALUE
                mealInstructionsText.ellipsize = null
                btnToggleInstructions.text = "Show Less"
            }
            isExpanded = !isExpanded
        }

        return view
    }

    private fun updateFavoriteIcon() {
        if (isFavorite) {
            btnFavorite.setImageResource(R.drawable.baseline_favorite_red_24)
        } else {
            btnFavorite.setImageResource(R.drawable.baseline_favorite_24)
        }
    }

    private fun updateUI(meal: Meal) {
        Glide.with(requireContext()).load(meal.strMealThumb).into(mealImageView)
        mealNameText.text = meal.strMeal
        mealInstructionsText.text = meal.strInstructions


        val ingredients = mutableListOf<Ingredientss>()
        val mealClass = meal::class.java
        for (i in 1..20) {
            val ingredientField = mealClass.getDeclaredField("strIngredient$i")
            val measureField = mealClass.getDeclaredField("strMeasure$i")
            ingredientField.isAccessible = true
            measureField.isAccessible = true

            val ingredientName = ingredientField.get(meal) as? String
            val ingredientMeasure = measureField.get(meal) as? String

            if (!ingredientName.isNullOrBlank()) {
                val imageUrl =
                    "https://www.themealdb.com/images/ingredients/${ingredientName}-Small.png"
                ingredients.add(Ingredientss("$ingredientName $ingredientMeasure", imageUrl))
            }
        }
        ingredientsAdapter.updateList(ingredients)


        meal.strYoutube?.let { youtubeUrl ->
            if (youtubeUrl.isNotBlank()) {
                val videoId = youtubeUrl.substringAfter("v=")
                youtubePlayerView.addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                    override fun onReady(youTubePlayer: YouTubePlayer) {
                        youTubePlayer.cueVideo(videoId, 0f)
                    }
                })
            }
        }
    }
}
