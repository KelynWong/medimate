package com.example.medimate.ui.games

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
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
import kotlin.math.min

@Composable
fun AvatarScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD1F1E0))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(20.dp))
        Spacer(modifier = Modifier.height(5.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()

        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 200.dp)
                    .align(Alignment.BottomCenter),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                PetStatus()
            }
            Image(
                painter = painterResource(id = R.drawable.avatar1_1), // Replace with your image
                contentDescription = "Pet Image",
                modifier = Modifier
                    .size(300.dp)
                    .align(Alignment.TopCenter)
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
        Text(text = "My Avatar", fontSize = 24.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun PetStatus() {
    Column(
        modifier = Modifier.fillMaxWidth().fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Dino", fontSize = 24.sp, fontWeight = FontWeight.Bold)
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
        Image(
            painter = painterResource(id = R.drawable.dino_change), // Replace with your image
            contentDescription = "Evolve Image",
            modifier = Modifier
                .size(500.dp)
        )
    }
}

@Composable
fun PetExperience(progress: Float) {
    Column (modifier = Modifier.fillMaxWidth().padding(top=80.dp).padding(bottom = 10.dp)) {
        Text("Dino", fontSize = 30.sp, fontWeight = FontWeight.Bold,textAlign = TextAlign.Center,modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp))
        Box(modifier = Modifier.fillMaxWidth().height(10.dp).padding(bottom = 5.dp), contentAlignment = Alignment.Center) {
            LinearProgressIndicator(
                progress = { 0.6f },
                modifier = Modifier.width(200.dp).height(8.dp),
            )
        }
        Text("EXP 400/10000", fontSize = 12.sp,textAlign = TextAlign.Center,modifier = Modifier.fillMaxWidth())
    }
}

@Composable
fun PetWeightHeightState() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top=8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("0.89 kg", fontWeight = FontWeight.Bold)
            Text("WEIGHT")
        }
        VerticalDivider(Modifier.height(35.dp), color = Color.Gray)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("0.18 m", fontWeight = FontWeight.Bold)
            Text("HEIGHT")
        }
        VerticalDivider(Modifier.height(35.dp), color = Color.Gray)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Baby", fontWeight = FontWeight.Bold)
            Text("STATE")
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
        "Please eat your medication on time and I will evolve!!",
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewAvatar() {
    AvatarScreen()
}
