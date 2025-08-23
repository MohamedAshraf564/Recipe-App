package com.example.theproject.Search
import retrofit2.http.Query
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.GET

interface API {
    //filter.php?c=Seafood
    @GET("filter.php?c=Seafood")
    suspend fun getMeals(): Response<SearchMeals>
    //api/json/v1/1/search.php?f=a
    @GET("search.php")
    suspend fun searchMeals(
        @Query("s")
        query: String
    ): Response<SearchMeals>
    @GET("lookup.php")
    fun getMealById(
        @Query("i")
        mealId: String
    ): Response<SearchMeals>
}