package com.example.theproject.data.repository

import com.example.theproject.data.model.AllMealsResponse
import com.example.theproject.data.model.SingleRandomMealResponse
import com.example.theproject.ui.details.MealDetails.Meal

class MealsRepositoryImpl (private val apiService: ApiService) : MealsRepository {
    override suspend fun getRandomMeal(): SingleRandomMealResponse {
        return apiService.getRandomMeal()
    }

    override suspend fun getAllMeals(): AllMealsResponse {
        return apiService.getAllMealsWithFirstLetter()
    }

    override suspend fun getMealDetails(mealId: String): Meal {
        val response = apiService.getMealDetails(mealId)
        return response.meals.firstOrNull() ?: throw Exception("Meal not found")
    }

}






