package com.example.medimate.ui.rewards

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.medimate.R

@Composable
fun RewardHistory() {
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
            modifier = Modifier.padding(16.dp)
        )

        Text(
            text = "Latest Record",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 0.dp)
        )

        // Points Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val pointClaimHistory = listOf(
                "Claim FairPrice eVoucher on 18 Dec 2025",
                "Claim FairPrice eVoucher on 18 Dec 2025",
                "Claim FairPrice eVoucher on 18 Dec 2025",
                "Claim FairPrice eVoucher on 18 Dec 2025"
            )
            RecordHistory(pointClaimHistory, Color(0xFFA8DADC), Modifier.weight(3f))
            RewardHistoryButton(Color(0xFFA8DADC), Modifier.weight(1f))
        }

        // Catalogue
        Text(
            text = "Expiring Soon",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 0.dp)
        )

        // Rewards List
        val rewardExpiring = mapOf(
            "$5 FairPrice eVoucher" to 750,
            "$10 FairPrice eVoucher" to 1500
        )
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .heightIn(max = 300.dp)
        ) {
            for ((voucher, points) in rewardExpiring) {
                RewardItemHistory(voucher, points)
            }
        }

        Text(
            text = "Active",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 0.dp)
        )
        // Rewards List
        val rewardActive = mapOf(
            "$5 FairPrice eVoucher" to 750,
            "$10 FairPrice eVoucher" to 1500
        )
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .heightIn(max = 300.dp)
        ) {
            for ((voucher, points) in rewardActive) {
                RewardItemHistory(voucher, points)
            }
        }

    }
}

@Composable
fun RecordHistory(pointClaimHistory: List<String>, color: Color, modifier: Modifier) {
    Box(
        modifier = modifier
            .height(80.dp)
            .fillMaxWidth()
            .padding(3.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(color),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 2.dp)
                .verticalScroll(rememberScrollState())
        ) {
            for (claim in pointClaimHistory) {
                Spacer(Modifier.height(5.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "\u2022",
                        fontSize = 14.sp,
                        modifier = Modifier.padding(end = 8.dp)
                    ) // Bullet point
                    Text(text = claim, fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun RewardHistoryButton(color: Color, modifier: Modifier) {
    Box(
        modifier = modifier
            .height(80.dp)
            .fillMaxWidth()
            .padding(3.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(color),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Button(
                onClick = { /* View history */ },
                shape = RoundedCornerShape(2.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_trophy_black_24),
                        contentDescription = "View history",
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "View History",
                        fontSize = 13.sp,
                        lineHeight = 13.sp,
                        color = Color.Black,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

        }
    }
}

@Composable
fun RewardItemHistory(voucher: String, points: Int) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFA8DADC)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = R.drawable.ic_trophy_black_24), // Replace with actual image resource
                contentDescription = "FairPrice Logo",
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = voucher, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(text = "$points Healthpoints", fontSize = 14.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRewardHistory() {
    RewardHistory()
}