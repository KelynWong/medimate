package com.example.medimate.ui.achievements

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
import com.example.medimate.ui.games.AvatarScreen
import com.example.medimate.ui.games.GashaponScreen
import com.example.medimate.ui.rewards.RewardHistory
import com.example.medimate.ui.rewards.RewardsScreen
import com.example.medimate.ui.theme.MediMateTheme


class AchievementsFragment : Fragment() {

//    private lateinit var homeViewModel: HomeViewModel

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        val homeDataRepository = HomeDataRepository()
//        homeViewModel = HomeViewModel(homeDataRepository)

        val composeView = ComposeView(requireContext()).apply {
            setContent {
                MediMateTheme {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 56.dp)
                    ) {
                        val navController = rememberNavController()
                        NavHost(navController, startDestination = "achievements") {
                            composable("achievements") {
                                AchievementScreen(
                                    onRewardClick = { navController.navigate("reward") },
                                    onGameClick = { navController.navigate("game") },
                                    onAvatarClick = { navController.navigate("avatarscreen") })
                            }
                            composable("reward") {
                                RewardsScreen(
                                    navController = navController,
                                    onRewardHistoryClick = { navController.navigate("rewardhistory") }
                                )
                            }
                            composable("rewardhistory") {
                                RewardHistory(navController = navController)
                            }
                            composable("game") {
                                GashaponScreen(navController = navController)
                            }
                            composable("avatarscreen") {
                                AvatarScreen(navController = navController)
                            }
                        }
                    }
                }
            }
        }
        return composeView
    }
}