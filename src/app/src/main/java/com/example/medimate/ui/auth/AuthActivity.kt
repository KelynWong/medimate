package com.example.medimate.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medimate.BaseActivity
import com.example.medimate.MainActivity
import com.example.medimate.ui.theme.MediMateTheme

class AuthActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MediMateTheme(context = this) {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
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
}
