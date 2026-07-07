package com.example.theproject.data.repository

import com.example.theproject.data.model.AllMealsResponse
import com.example.theproject.data.model.SingleRandomMealResponse
import com.example.theproject.ui.details.MealDetails.Details


import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("random.php")
    suspend fun getRandomMeal(): SingleRandomMealResponse

    @GET("search.php?f=b")
    suspend fun getAllMealsWithFirstLetter(): AllMealsResponse


    @GET("lookup.php")
    suspend fun getMealDetails(@Query("i") mealId: String): Details






}