package com.example.medimate.ui.games

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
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
fun GashaponScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
//            .background(MaterialTheme.colorScheme.primaryContainer)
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
                .fillMaxSize()
//                .background(
//                    MaterialTheme.colorScheme.primaryContainer
//                )
                .padding(16.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(), // Optional padding from the edge
                horizontalArrangement = Arrangement.End
            ) {
                LikeCounter(100)
            }
            Spacer(modifier = Modifier.height(16.dp))
            GameScreen()
        }
    }
}

@Composable
fun LikeCounter(likes: Int) {
    Row(
        modifier = Modifier
            .border(2.dp, MaterialTheme.colorScheme.inverseSurface, shape = RoundedCornerShape(50))
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.heart), // Use a heart drawable
            contentDescription = "Heart",
            tint = Color.Red,
            modifier = Modifier
                .width(30.dp)
                .height(30.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = likes.toString(),
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun GameScreen() {
    val vouchers = listOf(
        "$100 FairPrice Voucher",
        "$50 FairPrice Voucher",
        "$20 FairPrice Voucher",
        "$100 FairPrice Voucher",
        "$50 FairPrice Voucher",
        "$20 FairPrice Voucher"
    )
    Box(
        modifier = Modifier
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GashaponMachine(vouchers)
            Text(
                "Try your luck to win incredible prices!",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
fun GashaponMachine(vouchers: List<String> = listOf()) {
    Column(
        modifier = Modifier
            .width(350.dp) // Increased width
            .height(500.dp) // Increased height
            .padding(16.dp)
            .border(2.dp, Color.Black, RoundedCornerShape(16.dp)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopMachine()
        HorizontalDivider(thickness = 3.dp, color = Color.Black)
        MiddleMachine(vouchers)
        HorizontalDivider(thickness = 3.dp, color = Color.Black)
        BottomMachine()
    }
}

@Composable
fun customColor() = MaterialTheme.colorScheme.primaryContainer

@Composable
fun TopMachine() {
    Card(
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = customColor())
    ) {1
        Text(
            text = "Gashapon Machine",
            style = MaterialTheme.typography.titleLarge, // Increased font size
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )
    }
}

@Composable
fun MiddleMachine(vouchers: List<String> = listOf()) {
    val positionsAndAngles = listOf(
        Triple(10.dp, 40.dp, -10f),   // Adjusted positions
        Triple(60.dp, 50.dp, 5f),
        Triple(30.dp, 60.dp, -5f),
        Triple(80.dp, 70.dp, 15f),
        Triple(40.dp, 80.dp, -15f),
        Triple(100.dp, 90.dp, 10f)
    )

    Card(
        shape = RoundedCornerShape(0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp), // Increased height
        colors = CardDefaults.cardColors(containerColor = customColor())
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.vouchers_group),
                contentDescription = "Voucher",
                modifier = Modifier
                    .width(400.dp) // Increased width
                    .height(400.dp) // Increased height
            )
//            vouchers.forEachIndexed { index, voucher ->
//                val (xOffset, yOffset, angle) = positionsAndAngles[index % positionsAndAngles.size]
//                Voucher(
//                    voucherType = voucher,
//                    modifier = Modifier
//                        .rotate(angle)
//                        .zIndex(index.toFloat())
//                        .offset(x = xOffset, y = yOffset)
//                )
//            }
        }
    }
}

@Composable
fun BottomMachine() {
    Card(
        shape = RoundedCornerShape(bottomEnd = 16.dp, bottomStart = 16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(400.dp), // Increased height
        colors = CardDefaults.cardColors(containerColor = customColor())
    ) {
        Row(
            modifier = Modifier
                .padding(top = 15.dp, start = 35.dp)
                .fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .width(132.dp) // Increased size
                    .height(132.dp)
                    .padding(start = 10.dp)
                    .clickable { /* Redeem Reward */ }
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.gashaponbutton),
                    contentDescription = "Redeem",
                    modifier = Modifier.fillMaxSize(),
                    tint = Color.Unspecified
                )
            }
            Spacer(modifier = Modifier.width(40.dp))
            Box(
                modifier = Modifier
                    .border(2.dp, Color.Black, RectangleShape)
                    .width(70.dp) // Increased size
                    .height(70.dp)
            ) {
                Text(
                    text = "100\nPoints",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Box(
                modifier = Modifier
                    .border(2.dp, Color.Black, RectangleShape)
                    .width(13.dp) // Increased size
                    .height(35.dp)
                    .background(Color.Gray)
            ) {

            }
        }
    }
}

@Composable
fun Voucher(voucherType: String, modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFA8DADC)),
        shape = RoundedCornerShape(3.dp),
        modifier = modifier
            .width(150.dp) // Increased width
            .height(30.dp) // Increased height
            .padding(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(2.dp)
        ) {
            Column {
                Text(
                    text = voucherType,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                ) // Increased font size
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGashapon() {
    val navController = rememberNavController()
    GashaponScreen(navController)
}