package com.example.medimate.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.tooling.preview.Preview
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView

class HomeFragment : Fragment() {

    private lateinit var homeViewModel: HomeViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)

        // Replace the traditional view with ComposeView
        val composeView = ComposeView(requireContext()).apply {
            setContent {
                HomeScreen(homeViewModel)
            }
        }

        return composeView
    }
}

@Composable
fun HomeScreen(homeViewModel: HomeViewModel) {
    // Observe LiveData and display content
    val text = homeViewModel.text.observeAsState("")

    Column(modifier = Modifier) {
        Text(text = text.value)
    }
}

@Preview
@Composable
fun PreviewHomeScreen() {
    HomeScreen(homeViewModel = HomeViewModel()) // Use default or mock ViewModel for preview
}
