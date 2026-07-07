package com.example.theproject.data.repository

import android.content.Context
import com.example.theproject.data.local.AppDatabase
import com.example.theproject.data.local.dao.UserDao
import com.example.theproject.data.local.entity.UserEntity
import com.example.theproject.util.Pbkdf2Utils

class UserRepository(context: Context) {
    private val userDao: UserDao = AppDatabase.getInstance(context).UserDao()

    suspend fun register(username: String, email: String, rawPassword: String): Result<Unit> {
        if (userDao.getUserByEmail(email) != null)
            return Result.failure(IllegalStateException("Email already used"))
        if (userDao.getUserByUsername(username) != null)
            return Result.failure(IllegalStateException("Username already used"))

        val salt = Pbkdf2Utils.generateSalt()
        val hashB64 = Pbkdf2Utils.hashBase64(rawPassword, salt)
        val saltB64 = Pbkdf2Utils.toBase64(salt)

        val entity = UserEntity(
            username = username,
            email = email,
            passwordHash = hashB64,
            passwordSalt = saltB64
        )

        userDao.insertUser(entity)
        return Result.success(Unit)
    }

    suspend fun login(email: String, rawPassword: String): Result<UserEntity> {
        val user = userDao.getUserByEmail(email) ?: return Result.failure(IllegalArgumentException("User not found"))
        val salt = Pbkdf2Utils.fromBase64(user.passwordSalt)
        val candidateHash = Pbkdf2Utils.hashBase64(rawPassword, salt)
        return if (candidateHash == user.passwordHash) Result.success(user)
        else Result.failure(IllegalArgumentException("Invalid credentials"))
    }

    suspend fun getUserByEmail(email: String) = userDao.getUserByEmail(email)
    suspend fun getUserById(id: Int) = userDao.getUserById(id)
}
