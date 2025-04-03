package com.example.medimate.ui.rewards

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.medimate.R

@Composable
fun RewardHistory(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        // Top Bar
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(id = R.string.home_back)
            )
        }
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(16.dp, 0.dp, 16.dp, 16.dp)
        ) {
            // Header
            Text(
                text = stringResource(R.string.reward_history_title),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )

            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.reward_history_latest_record),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            Row(
                modifier = Modifier.height(110.dp)
            ) {

                // Points Section
                Card(
                    shape = RoundedCornerShape(5.dp, 5.dp, 5.dp, 5.dp),
                    modifier = Modifier
                        .weight(0.8f)
                        .padding(0.dp, 3.dp, 3.dp, 3.dp)
                ) {

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        val pointClaimHistory = listOf(
                            stringResource(R.string.reward_history_claim_fairprice, "18 Dec 2025"),
                            stringResource(
                                R.string.reward_history_claim_coldstorage,
                                "19 Dec 2025"
                            ),
                            stringResource(R.string.reward_history_claim_shengsiong, "20 Dec 2025"),
                            stringResource(R.string.reward_history_claim_fairprice, "21 Dec 2025"),
                            stringResource(R.string.reward_history_claim_fairprice, "22 Dec 2025"),
                            stringResource(R.string.reward_history_claim_fairprice, "23 Dec 2025")
                        )
                        Column(
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .weight(0.8f)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(5.dp, 5.dp, 5.dp, 5.dp)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(4.dp) // Add vertical spacing
                            ) {
                                for (claim in pointClaimHistory) {
                                    RecordHistory(claim)
                                }
                            }
                        }
                    }
                }
                RewardHistoryButton(Color(0xFFA8DADC), Modifier.weight(0.20f))
            }

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Spacer(Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.reward_history_expiring_soon),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )

                // Rewards List
                val rewardExpiring = mapOf(
                    "$5 FairPrice ${stringResource(R.string.evoucher)}" to 750,
                    "$10 Cold Storage ${stringResource(R.string.evoucher)}" to 1500,
                    "$5 FairPrice ${stringResource(R.string.evoucher)}" to 750,
                    "$10 Sheng Siong ${stringResource(R.string.evoucher)}" to 1500
                )

                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                ) {
                    for ((voucher, points) in rewardExpiring) {
                        val imageRes = when {
                            "FairPrice" in voucher -> R.drawable.fairprice
                            "Sheng Siong" in voucher -> R.drawable.sheng_siong
                            "Cold Storage" in voucher -> R.drawable.cold_storage
                            else -> R.drawable.reward // Optional default case
                        }
                        RewardItemHistory(voucher, points, imageRes)
                    }
                }

            }

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Spacer(Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.reward_history_active),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
                // Rewards List
                val rewardActive = mapOf(
                    "$5 FairPrice ${stringResource(R.string.evoucher)}" to 750,
                    "$10 Sheng Siong ${stringResource(R.string.evoucher)}" to 1500,
                    "$52 FairPrice ${stringResource(R.string.evoucher)}" to 750,
                    "$11 Sheng Siong ${stringResource(R.string.evoucher)}" to 1500
                )
                Column(
                    modifier = Modifier
                        .verticalScroll(rememberScrollState())
                ) {
                    for ((voucher, points) in rewardActive) {
                        val imageRes = when {
                            "FairPrice" in voucher -> R.drawable.fairprice
                            "Sheng Siong" in voucher -> R.drawable.sheng_siong
                            "Cold Storage" in voucher -> R.drawable.cold_storage
                            else -> R.drawable.reward // Optional default case
                        }
                        RewardItemHistory(voucher, points, imageRes)
                    }
                }
            }
        }
    }
}

@Composable
fun RecordHistory(pointClaim: String) {
    Box(
        modifier = Modifier
            .heightIn(min = 30.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.onPrimary),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = pointClaim,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(start = 2.dp)
        )
    }
}

@Composable
fun RewardHistoryButton(color: Color, modifier: Modifier) {
    Box(
        modifier = modifier
            .height(110.dp)
            .fillMaxWidth()
            .padding(3.dp, 3.dp, 0.dp, 3.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .clickable { },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.history),
                contentDescription = "View history",
                modifier = Modifier
                    .width(50.dp)
                    .height(50.dp),
            )
            Spacer(modifier = Modifier.height(4.dp)) // Add some space between the icon and text
            Text(
                text = stringResource(R.string.reward_history_view_history),
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 14.sp,
                color = Color.Black,
                textAlign = TextAlign.Center
            )
        }
    }
}


@Composable
fun RewardItemHistory(voucher: String, points: Int, logo: Int) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp, 8.dp, 0.dp, 8.dp),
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
            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = voucher,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.reward_history_points_format, points),
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRewardHistory() {
    val navController = rememberNavController()
    RewardHistory(navController)
}