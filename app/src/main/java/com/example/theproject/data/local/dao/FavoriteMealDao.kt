package com.example.theproject.data.local.dao
import androidx.room.*
import androidx.lifecycle.LiveData
import androidx.room.Insert
import androidx.room.Query
import com.example.theproject.data.local.entity.FavoriteMeal
@Dao
interface FavoriteMealDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteMeal)

    @Query("DELETE FROM favorites WHERE idMeal = :mealId")
    suspend fun deleteFavorite(mealId: String)

    @Query("SELECT * FROM favorites")
    fun getAllFavorites(): LiveData<List<FavoriteMeal>>
}