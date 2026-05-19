package com.gramasuvidha.portal

import android.app.Application
import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.gramasuvidha.portal.data.local.AppDatabase

val Context.dataStore by preferencesDataStore(name = "settings")

class GramaSuvidhaApplication : Application() {
    companion object {
        lateinit var instance: GramaSuvidhaApplication
            private set

        val database: AppDatabase by lazy {
            AppDatabase.getDatabase(instance)
        }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}
