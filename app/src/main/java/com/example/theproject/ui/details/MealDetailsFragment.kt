package com.example.theproject.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.theproject.R
import com.example.theproject.data.local.FavoriteViewModel
import com.example.theproject.data.local.entity.FavoriteMeal
import com.example.theproject.data.repository.MealsRepositoryImpl
import com.example.theproject.data.repository.RetrofitInstance
import com.example.theproject.ui.details.pojo.Meal
import kotlinx.coroutines.launch

class MealDetailsFragment : Fragment() {

    private lateinit var recyclerIngredients: RecyclerView
    private lateinit var ingredientsAdapter: IngredientsAdapter
    private lateinit var mealImageView: ImageView
    private lateinit var mealNameText: TextView
    private lateinit var mealInstructionsText: TextView
    private lateinit var btnFavorite: ImageButton

    private lateinit var favoriteViewModel: FavoriteViewModel
    private var currentMeal: Meal? = null

    private val mealsRepository by lazy { MealsRepositoryImpl(RetrofitInstance.api) }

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


        ingredientsAdapter = IngredientsAdapter(emptyList())
        recyclerIngredients.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        recyclerIngredients.adapter = ingredientsAdapter


        favoriteViewModel = FavoriteViewModel.create(requireContext())


        val mealId = arguments?.getString("mealId") ?: ""
        if (mealId.isNotEmpty()) {
            fetchMealDetails(mealId)
        }


        btnFavorite.setOnClickListener {
            currentMeal?.let { meal ->
                val favoriteMeal = FavoriteMeal(
                    idMeal = meal.idMeal ?: "",
                    strMeal = meal.strMeal ?: "",
                    strMealThumb = meal.strMealThumb ?: ""
                )
                favoriteViewModel.addFavorite(favoriteMeal)

                Toast.makeText(requireContext(), "Added to favorites", Toast.LENGTH_SHORT).show()
            }
        }


        return view
    }

    private fun fetchMealDetails(mealId: String) {
        lifecycleScope.launch {
            try {
                val meal = mealsRepository.getMealDetails(mealId)
                currentMeal = meal  // store meal for favorite button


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

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
