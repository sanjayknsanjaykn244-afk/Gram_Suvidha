package com.gramasuvidha.portal.utils

import android.content.Context
import java.util.Locale

class LanguageManager(private val context: Context) {
    private val preferences = context.getSharedPreferences("settings", Context.MODE_PRIVATE)

    fun getCurrentLanguage(): String {
        return preferences.getString(KEY_LANGUAGE, "en") ?: "en"
    }

    fun setLanguage(language: String) {
        preferences.edit().putString(KEY_LANGUAGE, language).apply()
    }

    fun applySavedLanguage() {
        val locale = Locale(getCurrentLanguage())
        Locale.setDefault(locale)
    }

    companion object {
        private const val KEY_LANGUAGE = "language"
    }
}
