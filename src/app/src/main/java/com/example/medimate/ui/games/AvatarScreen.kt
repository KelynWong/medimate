package com.example.medimate.ui.games

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.medimate.R
import kotlin.math.min

@Composable
fun AvatarScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        // Top Bar
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(id = R.string.home_back)
            )
        }
        AvatarBody(navController)
    }
}

@Composable
fun AvatarBody(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(20.dp))

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f) // Takes remaining space
        ) {
            // Calculate overlap dynamically (e.g., 40% of image height)
            val overlapHeight = maxHeight * 0.34f

            // Card (positioned with overlap)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(top = overlapHeight),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background)
            ) {
                PetStatus()
            }

            // Image (centered above the card)
            Image(
                painter = painterResource(id = R.drawable.avatar1_1),
                contentDescription = "Pet Image",
                modifier = Modifier
                    .size(300.dp)
                    .align(Alignment.TopCenter)
                    .zIndex(1f) // Ensures image stays on top
            )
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
            text = stringResource(R.string.avatar_title),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun PetStatus() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
//        Text("Dino", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        val exp = 100
        val maxExp = 10000
        val progress = min(exp.toFloat() / maxExp.toFloat(), 1.0f)
        PetExperience(progress)
        PetWeightHeightState()
        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider(thickness = 1.dp, color = Color.Gray)
//        PetLevel()
//        Spacer(modifier = Modifier.height(20.dp))
//        HorizontalDivider(thickness = 1.dp, color = Color.Gray)
        PetWord()
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center // Centers the image
        ) {
            Image(
                painter = painterResource(id = R.drawable.dino_change),
                contentDescription = "Evolve Image",
                modifier = Modifier.size(300.dp), // Adjust as needed
            )
        }
    }
}

@Composable
fun PetExperience(progress: Float) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 80.dp)
            .padding(bottom = 10.dp)
    ) {
        Text(
            stringResource(R.string.avatar_pet_name),
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .padding(bottom = 5.dp),
            contentAlignment = Alignment.Center
        ) {
            LinearProgressIndicator(
                progress = { 0.6f },
                modifier = Modifier
                    .width(200.dp)
                    .height(8.dp),
            )
        }
        Text(
            stringResource(R.string.avatar_exp_text, 400, 10000),
            style = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun PetWeightHeightState() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.avatar_weight_value), fontWeight = FontWeight.Bold)
            Text(stringResource(R.string.avatar_weight_label))
        }
        VerticalDivider(Modifier.height(35.dp), color = Color.Gray)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.avatar_height_value), fontWeight = FontWeight.Bold)
            Text(stringResource(R.string.avatar_height_label))
        }
        VerticalDivider(Modifier.height(35.dp), color = Color.Gray)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.avatar_state_value), fontWeight = FontWeight.Bold)
            Text(stringResource(R.string.avatar_state_label))
        }
    }
}

@Composable
fun PetLevel() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            "Level", fontSize = 18.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.Start)
                .fillMaxWidth()
                .padding(20.dp, 10.dp, 0.dp, 10.dp)
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            listOf(1, 2, 5, 6, 10).forEach { level ->
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            if (level == 5) Color.Green else Color.Gray,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(level.toString(), color = Color.White)
                }
                Spacer(modifier = Modifier.width(20.dp))
            }
        }
    }
}

@Composable
fun PetWord() {
    Text(
        stringResource(R.string.avatar_pet_message),
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewAvatar() {
    val navController = rememberNavController()
    AvatarScreen(navController)
}
