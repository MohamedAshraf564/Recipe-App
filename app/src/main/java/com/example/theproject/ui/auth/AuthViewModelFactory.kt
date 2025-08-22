package com.example.theproject.ui.auth

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.theproject.data.prefs.Prefs
import com.example.theproject.data.remote.RemoteDataSource
import com.example.theproject.data.repository.UserRepository

class AuthViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            val repo = UserRepository(context)
            val prefs = Prefs(context)
            return AuthViewModel(repo, prefs) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
