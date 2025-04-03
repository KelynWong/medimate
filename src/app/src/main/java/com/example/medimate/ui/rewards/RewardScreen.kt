package com.example.medimate.ui.rewards

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.medimate.R


@Composable
fun RewardsScreen(navController: NavController, onRewardHistoryClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        // Top Bar
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(id = R.string.home_back)
            )
        }

        // Header
        Text(
            text = stringResource(R.string.rewards_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp, 0.dp, 16.dp, 8.dp)
        )

        // Points Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            PointsCard(
                "2150",
                stringResource(R.string.rewards_my_healthpoints),
                R.drawable.heart,
                MaterialTheme.colorScheme.primaryContainer,
                Modifier.weight(1f),
                {})
            PointsCard(
                "5",
                stringResource(R.string.rewards_my_rewards),
                R.drawable.reward,
                MaterialTheme.colorScheme.primaryContainer,
                Modifier.weight(1f),
                onRewardHistoryClick
            )
        }

        // Catalogue
        Text(
            text = stringResource(R.string.rewards_catalogue),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 8.dp)
        )

        // Rewards List
        val rewardAll = mapOf(
            "$5 FairPrice ${stringResource(R.string.evoucher)}" to 750,
            "$10 Sheng Siong ${stringResource(R.string.evoucher)}" to 1500,
            "$11 Cold Storage ${stringResource(R.string.evoucher)}" to 1600,
            "$12 FairPrice ${stringResource(R.string.evoucher)}" to 1700,
            "$13 Cold Storage ${stringResource(R.string.evoucher)}" to 1800,
            "$14 Sheng Siong ${stringResource(R.string.evoucher)}" to 1900,
            "$15 FairPrice ${stringResource(R.string.evoucher)}" to 2000,
            "$16 Sheng Siong ${stringResource(R.string.evoucher)}" to 2100,
        )
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            for ((voucher, points) in rewardAll) {
                val imageRes = when {
                    "FairPrice" in voucher -> R.drawable.fairprice
                    "Sheng Siong" in voucher -> R.drawable.sheng_siong
                    "Cold Storage" in voucher -> R.drawable.cold_storage
                    else -> R.drawable.reward // Optional default case
                }
                RewardItem(voucher, points, imageRes)
            }
        }
    }
}

@Composable
fun PointsCard(
    points: String,
    label: String,
    icon: Int,
    color: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = color),
        modifier = modifier
            .fillMaxWidth()
            .padding(3.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = points,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(8.dp))
                Image(
                    painter = painterResource(icon), // Replace with your icon resource
                    contentDescription = "Points Icon",
                    modifier = Modifier.size(30.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
//                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun RewardItem(voucher: String, points: Int, logo: Int) {
    var showTaskDialog = remember { mutableStateOf(false) }
    val imageId = remember { mutableStateOf(logo) }
    val imageName = remember { mutableStateOf(voucher) }
    val formattedPoints = stringResource(R.string.reward_history_points_format, points)
    val imgDesc = remember { mutableStateOf(formattedPoints) }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                showTaskDialog.value = true
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxHeight(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = logo), // Replace with actual image resource
                contentDescription = "Logo",
                modifier = Modifier.size(70.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.fillMaxSize()) {
                Text(
                    text = voucher,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(text = stringResource(R.string.reward_history_points_format, points), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
    if (showTaskDialog.value) {
        TaskDialog(
            onDismiss = { showTaskDialog.value = false },
            imageId = imageId.value,
            imageName = imageName.value,
            imageDesc = imgDesc.value
        )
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
                            .size(300.dp)
                    )
                    Text(imageName, style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(imageDesc, style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(4.dp))

                    Row{
                        Column{
                            Button(onClick = { onDismiss() }) {
                                Text("Redeem", style = MaterialTheme.typography.titleSmall)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StreakSection() {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF56CFE1)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Keep up the good work !!!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                val days = listOf("Mon", "Tue", "Wed", "Thur", "Fri", "Sat", "Sun")
                val completed = setOf("Mon", "Tue", "Wed")
                days.forEach { day ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(RoundedCornerShape(50))
                                .background(if (completed.contains(day)) Color.Black else Color.Gray),
                            contentAlignment = Alignment.Center
                        ) {
                            if (completed.contains(day)) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_trophy_black_24), // Replace with actual checkmark resource
                                    contentDescription = "Completed",
                                    tint = Color.White
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = day, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRewardScreen() {
    val navController = rememberNavController()
    RewardsScreen(navController, onRewardHistoryClick = { })
}
