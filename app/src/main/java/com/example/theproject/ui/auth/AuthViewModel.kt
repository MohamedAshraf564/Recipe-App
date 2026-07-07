package com.example.theproject.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theproject.data.local.entity.UserEntity
import com.example.theproject.data.prefs.Prefs
import com.example.theproject.data.repository.UserRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repo: UserRepository,
    private val prefs: Prefs
) : ViewModel() {

    private val _registerResult = MutableLiveData<Result<Unit>?>()
    val registerResult: LiveData<Result<Unit>?> = _registerResult

    private val _loginResult = MutableLiveData<Result<UserEntity>?>()
    val loginResult: LiveData<Result<UserEntity>?> = _loginResult

    fun register(username: String, email: String, password: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repo.register(username, email, password)
            if (result.isSuccess) {
                val user = repo.getUserByEmail(email)
                user?.let {
                    prefs.isLoggedIn = true
                    prefs.loggedInUsername = it.username
                }
            }
            _registerResult.postValue(result)
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repo.login(email, password)
            if (result.isSuccess) {
                val user = result.getOrNull()
                user?.let {
                    prefs.isLoggedIn = true
                    prefs.loggedInUsername = it.username
                }
            }
            _loginResult.postValue(result)
        }
    }

    fun logout() {
        prefs.clear()
        _loginResult.postValue(null)
        _registerResult.postValue(null)
    }

    fun isAlreadyLoggedIn(): Boolean = prefs.isLoggedIn
    fun currentUsername(): String? = prefs.loggedInUsername

}
