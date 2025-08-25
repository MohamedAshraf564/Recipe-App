package com.example.theproject.data.repository

import com.example.receiptapp.data.model.AllMealsResponse
import com.example.receiptapp.data.model.SingleRandomMealResponse

interface MealsRepository {

    suspend fun getRandomMeal():SingleRandomMealResponse

    suspend fun getAllMeals():AllMealsResponse
}