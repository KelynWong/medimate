package com.example.medimate.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medimate.data.HomeDataRepository
import com.example.medimate.ui.theme.MediMateTheme

class HomeFragment : Fragment() {

    private lateinit var homeViewModel: HomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val homeDataRepository = HomeDataRepository()
        val factory = HomeViewModelFactory(homeDataRepository, requireContext())
        homeViewModel = ViewModelProvider(this, factory).get(HomeViewModel::class.java)

        val composeView = ComposeView(requireContext()).apply {
            setContent {
                MediMateTheme(context = requireContext()) {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 56.dp)
                    ) {
                        val navController = rememberNavController()

                        NavHost(navController, startDestination = "home") {
                            composable("home") {
                                HomeScreen(
                                    homeViewModel,
                                    onSettingsClick = { navController.navigate("settings") }
                                )
                            }
                            composable("settings") {
                                SettingsScreen(
                                    navController = navController,
                                    homeViewModel = homeViewModel
                                )
                            }
                            composable("profile") {
                                ProfileScreen(
                                    onBackClick = { navController.navigateUp() },
                                    homeViewModel = homeViewModel
                                )
                            }
                            composable("reminders") {
                                RemindersScreen(
                                    onBackClick = { navController.navigateUp() },
                                    homeViewModel = homeViewModel
                                )
                            }
                        }
                    }
                }
            }
        }

        return composeView
    }
}