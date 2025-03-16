package com.example.medimate.ui.notifications

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medimate.ui.theme.MediMateTheme

/*
TODO for this screen:

Add nicer graphs

Add additional screens for flow and CRUD.

 */

class NotificationsFragment : Fragment() {

//    private var notificationsViewModel: NotificationsViewModel

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        val homeDataRepository = HomeDataRepository()
//        notificationsViewModel = NotificationsViewModel(homeDataRepository)
        val composeView = ComposeView(requireContext()).apply {
            setContent {
                MediMateTheme {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 72.dp)
                    ) {
                        val navController = rememberNavController()

                        NavHost(navController, startDestination = "treatment") {
                            composable("treatment") {
                                TreatmentsScreen(
                                    onHealthDataClick = { navController.navigate("health_data") }
                                )
                            }
                            composable("health_data") {
                                HealthDataScreen(
                                    onBackClick = { navController.navigateUp() },
                                    onHistoryClick = { navController.navigate("history") }
                                )
                            }
                            composable("history") {
                                HistoryScreen(
                                    onBackClick = { navController.navigateUp() }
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