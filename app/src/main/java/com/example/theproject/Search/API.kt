package com.example.theproject.Search

import retrofit2.http.GET

interface API {

    // 🍽 Categories
    @GET("categories.php")
    suspend fun getCategoryImages(): CategoryImages

    // 🥗 Ingredients
    @GET("list.php?i=list")
    suspend fun getIngredientList(): List<MealXXXXXXX>

    @GET("npm/country-flag-emoji-json@2.0.0/dist/index.json")
    suspend fun getCountryFlags(): List<CountryImagesItem>

    @GET("list.php?c=list")
    suspend fun getCategories(): category

    @GET("list.php?a=list")
    suspend fun getCountries(): country

    @GET("list.php?i=list")
    suspend fun getIngredients(): ingrediants

    @GET("filter.php")
    suspend fun getMealsByCategory(
        @retrofit2.http.Query("c") category: String
    ): SearchMeals

    @GET("filter.php")
    suspend fun getMealsByCountry(
        @retrofit2.http.Query("a") area: String
    ): SearchMeals

    @GET("filter.php")
    suspend fun getMealsByIngredient(
        @retrofit2.http.Query("i") ingredient: String
    ): SearchMeals

    @GET("search.php")
    suspend fun searchMeals(
        @retrofit2.http.Query("s") query: String
    ): SearchMeals

    @GET("lookup.php")
    suspend fun getMealById(
        @retrofit2.http.Query("i") mealId: String
    ): SearchMeals
}
