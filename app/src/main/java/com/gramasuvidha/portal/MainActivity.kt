package com.gramasuvidha.portal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.gramasuvidha.portal.data.local.repository.LocalRepository
import com.gramasuvidha.portal.navigation.NavGraph
import com.gramasuvidha.portal.ui.theme.GramaSuvidhaTheme
import com.gramasuvidha.portal.utils.LanguageManager
import com.gramasuvidha.portal.viewmodel.SharedViewModel

class MainActivity : ComponentActivity() {
    private lateinit var languageManager: LanguageManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        languageManager = LanguageManager(this)
        languageManager.applySavedLanguage()

        setContent {
            GramaSuvidhaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val repository = remember { LocalRepository(GramaSuvidhaApplication.database) }
                    val sharedViewModel = remember { SharedViewModel(languageManager) }

                    NavGraph(
                        navController = navController,
                        repository = repository,
                        languageManager = languageManager,
                        sharedViewModel = sharedViewModel
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        languageManager.applySavedLanguage()
    }
}
