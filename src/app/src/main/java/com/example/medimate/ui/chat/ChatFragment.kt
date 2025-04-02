package com.example.medimate.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.medimate.ui.theme.MediMateTheme

class ChatFragment : Fragment() {

    private lateinit var chatViewModel: ChatViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        chatViewModel = ViewModelProvider(this).get(ChatViewModel::class.java)

        return ComposeView(requireContext()).apply {
            setContent {
                MediMateTheme(
                    context = requireContext(),
                    dynamicColor = false // Ensure we use our custom color scheme
                ) {
                    ChatScreen(viewModel = chatViewModel)
                }
            }
        }
    }
}
