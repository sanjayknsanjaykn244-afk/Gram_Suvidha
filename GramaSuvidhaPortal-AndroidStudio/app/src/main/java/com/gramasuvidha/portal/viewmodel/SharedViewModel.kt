package com.gramasuvidha.portal.viewmodel

import androidx.lifecycle.ViewModel
import com.gramasuvidha.portal.utils.LanguageManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SharedViewModel(private val languageManager: LanguageManager) : ViewModel() {
    private val _currentLanguage = MutableStateFlow(languageManager.getCurrentLanguage())
    val currentLanguage: StateFlow<String> = _currentLanguage.asStateFlow()

    private val _isOnline = MutableStateFlow(true)
    val isOnline: StateFlow<Boolean> = _isOnline.asStateFlow()

    fun updateLanguage(language: String) {
        languageManager.setLanguage(language)
        _currentLanguage.value = language
    }

    fun updateNetworkStatus(isOnline: Boolean) {
        _isOnline.value = isOnline
    }
}
