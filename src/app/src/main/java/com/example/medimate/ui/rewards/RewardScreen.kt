package com.example.medimate.ui.rewards

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.medimate.R


@Composable
fun RewardsScreen(onRewardHistoryClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Header
        Text(
            text = "Rewards",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 8.dp)
        )

        // Points Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            PointsCard("2150", "My Healthpoints", Color(0xFFA8DADC), Modifier.weight(1f), {})
            PointsCard(
                "5",
                "My Rewards",
                Color(0xFF457B9D),
                Modifier.weight(1f),
                onRewardHistoryClick
            )
        }

        // Catalogue
        Text(
            text = "Catalogue",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 8.dp)
        )

        // Rewards List
        val rewardAll = mapOf(
            "$5 FairPrice eVoucher" to 750,
            "$10 FairPrice eVoucher" to 1500,
            "$11 FairPrice eVoucher" to 1600,
            "$12 FairPrice eVoucher" to 1700,
            "$13 FairPrice eVoucher" to 1800,
            "$14 FairPrice eVoucher" to 1900,
            "$15 FairPrice eVoucher" to 2000,
            "$16 FairPrice eVoucher" to 2100,
        )
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            for ((voucher, points) in rewardAll) {
                RewardItem(voucher, points)
            }
        }
    }
}

@Composable
fun PointsCard(
    points: String,
    label: String,
    color: Color,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = color),
        modifier = modifier
            .height(95.dp)
            .fillMaxWidth()
            .padding(3.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(text = points, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    painter = painterResource(id = R.drawable.ic_trophy_black_24), // Replace with your icon resource
                    contentDescription = "Points Icon",
                    modifier = Modifier.size(24.dp)
                )
            }
            Text(text = label, fontSize = 14.sp)
        }
    }
}

@Composable
fun RewardItem(voucher: String, points: Int) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFA8DADC)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier
            .padding(16.dp)
            .height(55.dp)) {
            Image(
                painter = painterResource(id = R.drawable.ic_trophy_black_24), // Replace with actual image resource
                contentDescription = "FairPrice Logo",
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.fillMaxSize()) {
                Text(text = voucher, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(5.dp))
                Text(text = "$points Healthpoints", fontSize = 14.sp)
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
    RewardsScreen(onRewardHistoryClick = { })
}
