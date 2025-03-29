package com.example.medimate.ui.achievements

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.medimate.R

@Composable
fun AchievementScreen(
    onRewardClick: () -> Unit,
    onGameClick: () -> Unit,
    onAvatarClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HeaderSection()
        ProfileSection(onRewardClick, onGameClick, onAvatarClick)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BadgesSection()
            StreakSection()
            ChallengesSection()
        }
    }
}

@Composable
fun TaskDialog(
    onDismiss: () -> Unit,
    imageId: Int,
    imageName: String,
    imageDesc: String
) {

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)),
            shadowElevation = 8.dp
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onDismiss) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = stringResource(id = R.string.home_close)
                        )
                    }
                }
//                HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Clickable Image
                    Image(
                        painter = painterResource(id = imageId), // Replace with your badge image
                        contentDescription = "Badge",
                        modifier = Modifier
                            .size(100.dp)
                    )
                    Text(imageName, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(imageDesc, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.achievement_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ProfileSection(
    onRewardClick: () -> Unit,
    onGameClick: () -> Unit,
    onAvatarClick: () -> Unit,
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(185.dp)
                        .padding(top = 8.dp)
                        .clickable { onAvatarClick() },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.avatar1_1), // Replace with your image
                        contentDescription = "Pet Image",
                        modifier = Modifier
                            .size(180.dp)
                            .align(Alignment.TopCenter)
                    )
                }
                Column {
                    Text(
                        text = stringResource(R.string.achievement_level_format, 5),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                    LinearProgressIndicator(
                        progress = { 0.4f },
                        modifier = Modifier
                            .padding(top = 4.dp, end = 30.dp)
                            .fillMaxWidth()
                            .weight(1f),
                    )
                }
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(top = 8.dp)
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                        .background(MaterialTheme.colorScheme.surfaceContainerLow),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Column(
                        modifier = Modifier

                            .fillMaxHeight()
                            .padding(top = 8.dp, bottom = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally

                    ) {
                        Text(
                            text = "2150",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier

                                .weight(1f)
                        )
                        Text(
                            text = stringResource(R.string.achievement_healthpoints),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier

                                .weight(1f)
                        )
                    }
                    Image(
                        painter = painterResource(id = R.drawable.heart),
                        contentDescription = "Redeem",
                        modifier = Modifier
                            .fillMaxHeight()
                            .size(40.dp)
                    )
                }

                Button(
                    onClick = onRewardClick,
                    shape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.achievement_redeem_reward),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Image(
                        painter = painterResource(id = R.drawable.reward),
                        contentDescription = "Redeem",
                        modifier = Modifier.size(40.dp)
                    )
                }
                Button(
                    onClick = onGameClick,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.achievement_play_games),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Image(
                        painter = painterResource(id = R.drawable.game),
                        contentDescription = "Redeem",
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun BadgesSection() {
    var showTaskDialog = remember { mutableStateOf(false) }
    val imageId = remember { mutableStateOf(0) }
    val imageName = remember { mutableStateOf("") }
    val imgDesc = remember { mutableStateOf("") }
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text = stringResource(R.string.achievement_badges_count, 12, 60),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf(
                    Triple(
                        stringResource(id = R.string.achievement_badge_early_bird_name),
                        stringResource(id = R.string.achievement_badge_early_bird_desc),
                        R.drawable.perfect,
                    ),
                    Triple(
                        stringResource(id = R.string.achievement_badge_punctual_pro_name),
                        stringResource(id = R.string.achievement_badge_punctual_pro_desc),
                        R.drawable.punctual,
                    ),
                    Triple(
                        stringResource(id = R.string.achievement_badge_consistency_champ_name),
                        stringResource(id = R.string.achievement_badge_consistency_champ_desc),
                        R.drawable.consistent,
                    )
                ).forEach { (name, description, imageRes) ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(3.dp)
                    ) {
                        Image(
                            painter = painterResource(id = imageRes),
                            contentDescription = name,
                            modifier = Modifier
                                .size(70.dp)
                                .clickable {
                                    showTaskDialog.value = true
                                    imageId.value = imageRes
                                    imageName.value = name
                                    imgDesc.value = description
                                }
                        )
                        if (showTaskDialog.value) {
                            TaskDialog(
                                onDismiss = { showTaskDialog.value = false },
                                imageId = imageId.value,
                                imageName = imageName.value,
                                imageDesc = imgDesc.value
                            )
                        }
                        Text(
                            text = name,
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.width(100.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun StreakSection() {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)

    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.achievement_weekly_streak),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(8.dp))
            //            Row(horizontalArrangement = Arrangement.spacedBy(20.dp, Alignment.Start), modifier = Modifier.fillMaxWidth()) {
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                val days = listOf(
                    R.string.achievement_mon,
                    R.string.achievement_tue,
                    R.string.achievement_wed,
                    R.string.achievement_thur,
                    R.string.achievement_fri,
                    R.string.achievement_sat,
                    R.string.achievement_sun
                )
                val completed = setOf(
                    R.string.achievement_mon,
                    R.string.achievement_tue,
                    R.string.achievement_wed
                )
                days.forEach { day ->
                    val dayText:String = stringResource(day)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(RoundedCornerShape(50))
                                .background(if (completed.contains(day)) Color.Black else Color.Gray),
                            contentAlignment = Alignment.Center
                        ) {
                            if (completed.contains(day)) {
                                Image(
                                    painter = painterResource(id = R.drawable.checked), // Replace with actual checkmark resource
                                    contentDescription = "Completed",
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = dayText,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun ChallengesSection() {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(
                text = stringResource(R.string.achievement_daily_challenges),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            val challenges = listOf(
                stringResource(R.string.achievement_challenge_morning) to 21,
                stringResource(R.string.achievement_challenge_afternoon) to 15,
                stringResource(R.string.achievement_challenge_daily) to 10
            )
            challenges.forEach { (challenge, points) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .height(80.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.8f)
                            .background(
                                MaterialTheme.colorScheme.surfaceContainerLow,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clip(RoundedCornerShape(12.dp))
                            .padding(8.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(0.8f)
                        ) {
                            Text(
                                text = challenge, style = MaterialTheme.typography.bodyMedium
                            )
                            Box(
                                modifier = Modifier
                                    .height(14.dp)
                                    .fillMaxWidth()
                                    .padding(end = 10.dp)
                                    .background(
                                        MaterialTheme.colorScheme.onPrimaryContainer,
                                        shape = RoundedCornerShape(20.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "0/1",
                                    color = Color.White,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.fillMaxHeight()
                                )
                            }
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxHeight()
                                .weight(0.2f)
                        ) {
                            Text(
                                text = "+$points",
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.weight(1f)
                            )
                            Image(
                                painter = painterResource(id = R.drawable.heart),
                                contentDescription = "Heart",
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .align(Alignment.CenterVertically)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAchievementScreen() {
    AchievementScreen(onRewardClick = { },
        onGameClick = { },
        onAvatarClick = { })
}