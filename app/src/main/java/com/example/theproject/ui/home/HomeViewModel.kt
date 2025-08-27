package com.example.theproject.ui.home

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theproject.data.repository.MealsRepositoryImpl
import com.example.theproject.data.repository.RetrofitInstance
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val mealsRepository = MealsRepositoryImpl(apiService = RetrofitInstance.api)
    val loadingLiveData = MutableLiveData<Boolean>()
    val successLiveData = MutableLiveData<HomeUiModel>()
    val errorLiveData = MutableLiveData<String>()

    init {
        getMeals()
    }
   private fun getMeals() {
        viewModelScope.launch(Dispatchers.IO) {
            loadingLiveData.postValue(true)
            try {
                val singleRandomMeal = async { mealsRepository.getRandomMeal() }
                val allMeals = async { mealsRepository.getAllMeals() }
                successLiveData.postValue(
                    HomeUiModel(
                        singleRandomMeal.await().meals?.first(),
                        allMeals.await().meals
                    )
                )
            } catch (e: Exception) {
                errorLiveData.postValue(e.message)
            } finally {
                loadingLiveData.postValue(false)
            }
        }
    }
}