package com.example.studentcontactapp.utils

import android.content.Context
import android.content.SharedPreferences

class PrefManager(context: Context) {

    private val pref: SharedPreferences =
        context.getSharedPreferences("MyAppPref", Context.MODE_PRIVATE)

    private val editor: SharedPreferences.Editor = pref.edit()

    // Simpan status login
    fun setLogin(isLoggedIn: Boolean, username: String) {
        editor.putBoolean("isLoggedIn", isLoggedIn)
        editor.putString("username", username)
        editor.apply()
    }

    // Ambil status login
    fun isLoggedIn(): Boolean {
        return pref.getBoolean("isLoggedIn", false)
    }

    fun getUsername(): String? {
        return pref.getString("username", "")
    }

    // Remember Me
    fun setRememberMe(remember: Boolean) {
        editor.putBoolean("rememberMe", remember)
        editor.apply()
    }

    fun isRememberMe(): Boolean {
        return pref.getBoolean("rememberMe", false)
    }

    // Logout
    fun logout() {
        editor.clear()
        editor.apply()
    }
}