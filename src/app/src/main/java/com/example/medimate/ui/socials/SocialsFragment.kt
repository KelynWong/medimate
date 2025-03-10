package com.example.medimate.ui.socials

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider

class SocialsFragment : Fragment() {

    private lateinit var socialsViewModel: SocialsViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        socialsViewModel = ViewModelProvider(this).get(SocialsViewModel::class.java)
        return ComposeView(requireContext()).apply {
            setContent {
                // Change to FamilyScheduleScreen(socialsViewModel) if you want the second screen
                SocialsScreen(socialsViewModel)
            }
        }
    }
}