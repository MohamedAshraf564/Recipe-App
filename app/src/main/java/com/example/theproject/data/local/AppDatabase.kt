package com.example.theproject.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.theproject.data.local.dao.FavoriteMealDao
import com.example.theproject.data.local.dao.UserDao
import com.example.theproject.data.local.entity.FavoriteMeal
import com.example.theproject.data.local.entity.UserEntity

@Database(entities = [UserEntity::class,FavoriteMeal::class], version = 1)

abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun favoriteMealDao(): FavoriteMealDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "theproject_db"
                ).build().also { INSTANCE = it }
            }
    }
}
