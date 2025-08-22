package com.example.theproject.data.prefs

import android.content.Context
import androidx.core.content.edit

class Prefs(context: Context) {
    private val sp = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)

    var isLoggedIn: Boolean
        get() = sp.getBoolean("is_logged_in", false)
        set(value) = sp.edit { putBoolean("is_logged_in", value) }

    var loggedInUsername: String?
        get() = sp.getString("logged_in_username", null)
        set(value) = sp.edit { putString("logged_in_username", value) }

    fun clear() = sp.edit {
        remove("is_logged_in")
        remove("logged_in_username")
    }
}
