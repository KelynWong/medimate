package com.example.medimate

import android.Manifest
import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import android.os.Bundle
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.example.medimate.databinding.ActivityMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.util.Locale

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding

    // SharedPreferences instance to directly get language preference
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        overridePendingTransition(R.anim.no_animation, R.anim.no_animation)
//        overrideActivityTransition(R.anim.no_animation, R.anim.no_animation, R.anim.no_animation)

        // Request notification permission at startup
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 0)
        }

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("settings", Context.MODE_PRIVATE)

        // Retrieve the language directly from SharedPreferences
        val selectedLanguage = getSelectedLanguage()

        // Update locale based on the retrieved language
        updateLocale(this, selectedLanguage)

        val navView: BottomNavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        navView.setupWithNavController(navController)
    }

    override fun attachBaseContext(newBase: Context) {
        // Initialize SharedPreferences
        val sharedPreferences = newBase.getSharedPreferences("settings", Context.MODE_PRIVATE)
        val selectedLanguage = sharedPreferences.getString("selected_language", "English") ?: "English"
        val localeUpdatedContext = updateLocale(newBase, selectedLanguage)
        super.attachBaseContext(localeUpdatedContext)
    }

    private fun getSelectedLanguage(): String {
        // Retrieve the language from SharedPreferences (default is "English")
        return sharedPreferences.getString("selected_language", "English") ?: "English"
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
}