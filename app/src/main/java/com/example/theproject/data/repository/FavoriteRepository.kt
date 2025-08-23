package com.example.theproject.data.repository

import androidx.lifecycle.LiveData
import com.example.theproject.data.local.dao.FavoriteMealDao
import com.example.theproject.data.local.entity.FavoriteMeal

class FavoriteRepository(private val favoriteDao: FavoriteMealDao) {

    fun getAllFavorites(): LiveData<List<FavoriteMeal>> = favoriteDao.getAllFavorites()

    suspend fun insertFavorite(
        favorite: FavoriteMeal
    ) = favoriteDao.insertFavorite(favorite)

    suspend fun deleteFavorite(
        mealId: String
    ) = favoriteDao.deleteFavorite(mealId)
}