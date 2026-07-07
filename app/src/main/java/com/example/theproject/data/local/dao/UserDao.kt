package com.example.theproject.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.theproject.data.local.entity.FavoriteMeal
import com.example.theproject.data.local.entity.UserEntity

@Dao
interface UserDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): UserEntity?

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getUserByUsername(username: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: Int): UserEntity?


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteMeal)

    @Query("SELECT * FROM favorites")
    fun getAllFavorites(): LiveData<List<FavoriteMeal>>

    @Query("DELETE FROM favorites WHERE idMeal = :mealId")
    suspend fun deleteFavorite(mealId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE idMeal = :mealId LIMIT 1)")
    suspend fun isFavorite(mealId: String): Boolean
}
