package com.example.theproject.Search

import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.Retrofit
object CountryRetrofit {
    private const val BASE_URL = "https://cdn.jsdelivr.net/"

    val api: API by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(API::class.java)
    }
}
