package com.example.medimate.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ChatScreen(
    modifier: Modifier = Modifier,
    viewModel: ChatViewModel = viewModel()
) {
    val messages by viewModel.messages.collectAsState()
    val quickReplies by viewModel.quickReplies.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8F8F8))
    ) {
        // Chat messages
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(messages) { message ->
                ChatMessageItem(message)
            }
        }

        // Quick replies
        if (quickReplies.isNotEmpty()) {
            QuickRepliesSection(
                quickReplies = quickReplies,
                onQuickReplySelected = { reply ->
                    viewModel.sendMessage(reply)
                }
            )
        }
    }
}

@Composable
fun ChatMessageItem(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isFromUser) Arrangement.End else Arrangement.Start
    ) {
        // Like button for bot messages
        if (!message.isFromUser) {
            LikeButton(
                onLike = { /* Handle like action */ },
                modifier = Modifier.padding(top = 8.dp, end = 4.dp)
            )
        }

        Column(
            horizontalAlignment = if (message.isFromUser) Alignment.End else Alignment.Start
        ) {
            // Message bubble
            Box(
                modifier = Modifier
                    .widthIn(max = 280.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (message.isFromUser) 16.dp else 4.dp,
                            bottomEnd = if (message.isFromUser) 4.dp else 16.dp
                        )
                    )
                    .background(
                        if (message.isFromUser) Color(0xFF4169E1) else Color(0xFFEEEEEE)
                    )
                    .padding(12.dp)
            ) {
                Text(
                    text = message.content,
                    color = if (message.isFromUser) Color.White else Color.Black
                )
            }

            // Pharmacy card if present
            if (message.pharmacyInfo != null) {
                Spacer(modifier = Modifier.height(8.dp))
                PharmacyCard(pharmacyInfo = message.pharmacyInfo)
            }
        }

        // Like button for user messages (invisible but keeps layout consistent)
        if (message.isFromUser) {
            Spacer(modifier = Modifier.width(28.dp))
        }
    }
}

@Composable
fun LikeButton(
    onLike: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onLike,
        modifier = modifier
            .size(28.dp)
    ) {
        Icon(
            imageVector = Icons.Default.ThumbUp,
            contentDescription = "Like",
            tint = Color.LightGray,
            modifier = Modifier.size(16.dp)
        )
    }
}

@Composable
fun PharmacyCard(
    pharmacyInfo: PharmacyInfo,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(vertical = 4.dp)
            .widthIn(max = 280.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = pharmacyInfo.name,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0000FF)
            )

            Row {
                Text(
                    text = "Phone: ${pharmacyInfo.phone}",
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Closes ${pharmacyInfo.closingTime}",
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                CategoryChip(text = "Health")
                CategoryChip(text = "Nutrition")
            }
        }
    }
}

@Composable
fun CategoryChip(
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = Color(0xFFF0F0F0)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            fontSize = 12.sp
        )
    }
}

@Composable
fun QuickRepliesSection(
    quickReplies: List<String>,
    onQuickReplySelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        quickReplies.forEach { reply ->
            OutlinedButton(
                onClick = { onQuickReplySelected(reply) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFF4169E1)
                )
            ) {
                Text(text = reply)
            }
        }
    }
}

