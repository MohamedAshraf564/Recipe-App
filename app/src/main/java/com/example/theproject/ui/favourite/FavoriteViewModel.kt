package com.example.theproject.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theproject.data.local.AppDatabase
import com.example.theproject.data.local.entity.FavoriteMeal
import com.example.theproject.data.repository.FavoriteRepository
import kotlinx.coroutines.launch

class FavoriteViewModel(private val repository: FavoriteRepository) : ViewModel() {

    val allFavorites: LiveData<List<FavoriteMeal>> = repository.getAllFavorites()

    fun addFavorite(favorite: FavoriteMeal) = viewModelScope.launch {
        repository.insertFavorite(favorite)
    }

    fun removeFavorite(mealId: String) = viewModelScope.launch {
        repository.deleteFavorite(mealId)
    }



    companion object {
        fun create(context: Context): FavoriteViewModel {
            val userDao = AppDatabase.getInstance(context).UserDao()
            val repository = FavoriteRepository(userDao)
            return FavoriteViewModel(repository)
        }
    }
}
