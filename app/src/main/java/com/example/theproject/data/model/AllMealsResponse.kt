package com.example.theproject.data.model

import com.google.gson.annotations.SerializedName

data class AllMealsResponse(

	@field:SerializedName("meals")
	val meals: List<MealsItem?>? = null
)