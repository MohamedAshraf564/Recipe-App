package com.example.theproject.data.repository

import androidx.lifecycle.LiveData
import com.example.theproject.data.local.dao.UserDao
import com.example.theproject.data.local.entity.FavoriteMeal

class FavoriteRepository(private val userDao: UserDao) {

    fun getAllFavorites(): LiveData<List<FavoriteMeal>> = userDao.getAllFavorites()

    suspend fun insertFavorite(favorite: FavoriteMeal) = userDao.insertFavorite(favorite)

    suspend fun deleteFavorite(mealId: String) = userDao.deleteFavorite(mealId)

}
