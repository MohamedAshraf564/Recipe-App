package com.example.theproject.data.repository

import com.example.receiptapp.data.model.AllMealsResponse
import com.example.receiptapp.data.model.SingleRandomMealResponse
import retrofit2.http.GET

interface ApiService {
    @GET("random.php")
    suspend fun getRandomMeal():SingleRandomMealResponse

    @GET("search.php?f=b")
    suspend fun getAllMealsWithFirstLetter(): AllMealsResponse
}