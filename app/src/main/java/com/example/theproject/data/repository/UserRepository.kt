package com.example.theproject.data.repository

import android.content.Context
import com.example.theproject.data.local.AppDatabase
import com.example.theproject.data.local.UserEntity
import com.example.theproject.data.remote.RemoteDataSource
import com.example.theproject.util.Pbkdf2Utils
import kotlin.Result

class UserRepository(context: Context) {
    private val userDao = AppDatabase.getInstance(context).userDao()

    suspend fun register(username: String, email: String, rawPassword: String): Result<Unit> {
        if (userDao.getByEmail(email) != null) return Result.failure(IllegalStateException("Email already used"))
        if (userDao.getByUsername(username) != null) return Result.failure(IllegalStateException("Username already used"))

        val salt = Pbkdf2Utils.generateSalt()
        val hashB64 = Pbkdf2Utils.hashBase64(rawPassword, salt)
        val saltB64 = Pbkdf2Utils.toBase64(salt)

        val entity = UserEntity(
            username = username,
            email = email,
            passwordHash = hashB64,
            passwordSalt = saltB64
        )

        userDao.insert(entity)
        return Result.success(Unit)
    }

    suspend fun login(email: String, rawPassword: String): Result<UserEntity> {
        val user = userDao.getByEmail(email) ?: return Result.failure(IllegalArgumentException("User not found"))
        val salt = Pbkdf2Utils.fromBase64(user.passwordSalt)
        val candidateHash = Pbkdf2Utils.hashBase64(rawPassword, salt)
        return if (candidateHash == user.passwordHash) Result.success(user)
        else Result.failure(IllegalArgumentException("Invalid credentials"))
    }

    suspend fun getUserByEmail(email: String): UserEntity? = userDao.getByEmail(email)
    suspend fun getUserById(id: Int): UserEntity? = userDao.getById(id)
}
