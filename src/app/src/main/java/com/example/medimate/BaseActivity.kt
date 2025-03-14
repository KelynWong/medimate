package com.example.medimate

import android.content.Context
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

open class BaseActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val sharedPreferences = newBase.getSharedPreferences("settings", Context.MODE_PRIVATE)
        val selectedLanguage = sharedPreferences.getString("selected_language", "English") ?: "English"
        val localeUpdatedContext = updateLocale(newBase, selectedLanguage)
        super.attachBaseContext(localeUpdatedContext)
    }

    private fun updateLocale(context: Context, language: String): Context {
        val locale = when (language) {
            "Chinese" -> Locale.SIMPLIFIED_CHINESE
            "Spanish" -> Locale("es")
            else -> Locale.ENGLISH
        }
        Locale.setDefault(locale)
        val config = context.resources.configuration
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }

    fun recreateActivity() {
        val intent = Intent(this, this::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
        finish()
    }
}