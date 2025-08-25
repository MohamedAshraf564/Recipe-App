package com.example.theproject.data.repository

import com.example.receiptapp.data.ApiService
import com.example.receiptapp.data.model.AllMealsResponse
import com.example.receiptapp.data.model.SingleRandomMealResponse

class MealsRepositoryImpl (private val apiService: ApiService) : MealsRepository {
    override suspend fun getRandomMeal(): SingleRandomMealResponse {
        return apiService.getRandomMeal()
    }

    override suspend fun getAllMeals(): AllMealsResponse {
        return apiService.getAllMealsWithFirstLetter()
    }
}