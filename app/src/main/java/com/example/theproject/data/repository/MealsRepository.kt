package com.example.theproject.data.repository
import com.example.theproject.data.model.AllMealsResponse
import com.example.theproject.data.model.SingleRandomMealResponse
import com.example.theproject.ui.details.MealDetails.Meal

interface MealsRepository {

    suspend fun getRandomMeal(): SingleRandomMealResponse

    suspend fun getAllMeals(): AllMealsResponse

    suspend fun getMealDetails(mealId: String): Meal


}