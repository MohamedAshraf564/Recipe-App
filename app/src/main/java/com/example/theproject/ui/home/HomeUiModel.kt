package com.example.theproject.ui.home

import com.example.theproject.data.model.MealsItem

data class HomeUiModel(
    val singleRandomMeal: MealsItem?,
    val allMeals: List<MealsItem?>?
)