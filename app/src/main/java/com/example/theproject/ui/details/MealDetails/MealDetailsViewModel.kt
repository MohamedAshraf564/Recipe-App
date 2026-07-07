package com.example.theproject.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.theproject.data.repository.MealsRepositoryImpl
import com.example.theproject.data.repository.RetrofitInstance
import com.example.theproject.ui.details.MealDetails.Meal
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MealDetailsViewModel(private val repository: MealsRepositoryImpl) : ViewModel() {

    private val _mealDetails = MutableStateFlow<Meal?>(null)
    val mealDetails: StateFlow<Meal?> = _mealDetails

    fun fetchMealDetails(mealId: String) {
        viewModelScope.launch {
            try {
                val meal = repository.getMealDetails(mealId)
                _mealDetails.value = meal
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            val repository = MealsRepositoryImpl(RetrofitInstance.api)
            return MealDetailsViewModel(repository) as T
        }
    }
}
