package com.example.medimate.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medimate.MainActivity
import com.example.medimate.ui.theme.MediMateTheme

class AuthActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MediMateTheme {
                val navController = rememberNavController()

                NavHost(navController, startDestination = "welcome") {
                    composable("welcome") {
                        WelcomeScreen(
                            onLoginClick = { navController.navigate("login") },
                            onSignUpClick = { navController.navigate("signup") }
                        )
                    }
                    composable("login") {
                            LoginScreen(
                                onBackClick = { navController.navigateUp() },
                                onLoginSuccess = {
                                    startActivity(
                                        Intent(
                                            this@AuthActivity,
                                            MainActivity::class.java
                                        )
                                    )
                                    finish()
                                },
                                onSignUpClick = { navController.navigate("signup") }
                            )

                    }
                    composable("signup") {

                            SignUpScreen(
                                onBackClick = { navController.navigateUp() },
                                onSignUpSuccess = {
                                    startActivity(
                                        Intent(
                                            this@AuthActivity,
                                            MainActivity::class.java
                                        )
                                    )
                                    finish()
                                }
                            )

                    }
                }
            }
        }
    }
}
