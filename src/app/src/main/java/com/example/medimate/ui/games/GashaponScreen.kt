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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import coil.decode.GifDecoder
import coil.request.ImageRequest
import com.example.medimate.R
import kotlin.random.Random
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay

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
    val context = LocalContext.current
    val showGif = remember { mutableStateOf(false) }
    val showTaskDialog = remember { mutableStateOf(false) }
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
            GashaponMachine(vouchers, showGif, showTaskDialog)
            Text(
                "Try your luck to win incredible prices!",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
            )
        }
        // Existing content goes here
        if (showGif.value) {
            // Load GIF (from URL or resources)
            val painter = rememberAsyncImagePainter(
                ImageRequest.Builder(context)
                    .data(R.drawable.celebration) // Replace with your GIF
                    .decoderFactory(GifDecoder.Factory())
                    .build()
            )
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painter,
                    contentDescription = "Animated GIF",
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
fun GashaponMachine(
    vouchers: List<String> = listOf(),
    showGif: MutableState<Boolean>,
    showTaskDialog: MutableState<Boolean>
) {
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
        BottomMachine(showGif, showTaskDialog)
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
    ) {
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
fun BottomMachine(showGif: MutableState<Boolean>, showTaskDialog: MutableState<Boolean>) {
    val imageId = remember { mutableStateOf(R.drawable.reward) }
    val imageName = remember { mutableStateOf("") }

    LaunchedEffect(showTaskDialog.value) {
        if (showTaskDialog.value) {
            val rewardAll = listOf(
                "$5 FairPrice eVoucher",
                "$10 Sheng Siong eVoucher",
                "$11 Cold Storage eVoucher",
                "$12 FairPrice eVoucher",
                "$13 Cold Storage eVoucher",
                "$14 Sheng Siong eVoucher",
                "$15 FairPrice eVoucher",
                "$16 Sheng Siong eVoucher"
            )

            val randomReward = rewardAll[Random.nextInt(rewardAll.size)]
            val imageRes = when {
                "FairPrice" in randomReward -> R.drawable.fairprice
                "Sheng Siong" in randomReward -> R.drawable.sheng_siong
                "Cold Storage" in randomReward -> R.drawable.cold_storage
                else -> R.drawable.reward // Optional default case
            }
            imageId.value = imageRes
            imageName.value = randomReward
        }
    }

    if (showTaskDialog.value) {
        TaskDialog(
            onDismiss = {
                showTaskDialog.value = false
                showGif.value = false
            },
            imageId = imageId.value,
            imageName = imageName.value,
        )
    }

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
                val rewardAll = listOf(
                    "$5 FairPrice eVoucher",
                    "$10 Sheng Siong eVoucher",
                    "$11 Cold Storage eVoucher",
                    "$12 FairPrice eVoucher",
                    "$13 Cold Storage eVoucher",
                    "$14 Sheng Siong eVoucher",
                    "$15 FairPrice eVoucher",
                    "$16 Sheng Siong eVoucher"
                )

                Icon(
                    painter = painterResource(id = R.drawable.gashaponbutton),
                    contentDescription = "Redeem",
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable {
                            showGif.value = true
                            showTaskDialog.value = true
                        },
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
fun TaskDialog(
    onDismiss: () -> Unit,
    imageId: Int,
    imageName: String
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
                }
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