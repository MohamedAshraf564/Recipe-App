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
    ): SearchMeals
    @GET("filter.php")
    suspend fun filterByCategory(
        @Query("c")
        category: String
    ): SearchMeals

    @GET("filter.php")
    suspend fun filterByIngredient(
        @Query("i")
        ingredient: String
    ): SearchMeals

    @GET("filter.php")
    suspend fun filterByCountry(
        @Query("a")
        area: String
    ): SearchMeals
    @GET("lookup.php")
    suspend fun getMealDetails(
        @Query("i")
        mealId: String
    ): SearchMeals
}