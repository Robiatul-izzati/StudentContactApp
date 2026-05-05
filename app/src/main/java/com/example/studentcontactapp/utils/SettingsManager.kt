package com.example.studentcontactapp.utils

import android.content.Context
import android.content.SharedPreferences

class SettingsManager(context: Context) {

    private val pref: SharedPreferences =
        context.getSharedPreferences("SettingsPref", Context.MODE_PRIVATE)

    private val editor: SharedPreferences.Editor = pref.edit()

    fun setDarkMode(value: Boolean) {
        editor.putBoolean("darkMode", value)
        editor.apply()
    }

    fun isDarkMode(): Boolean {
        return pref.getBoolean("darkMode", false)
    }

    fun setFontSize(size: Int) {
        editor.putInt("fontSize", size)
        editor.apply()
    }

    fun getFontSize(): Int {
        return pref.getInt("fontSize", 14)
    }

    fun setNotificationEnabled(value: Boolean) {
        editor.putBoolean("notification", value)
        editor.apply()
    }

    fun isNotificationEnabled(): Boolean {
        return pref.getBoolean("notification", true)
    }
}