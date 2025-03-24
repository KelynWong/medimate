package com.example.medimate.ui.health

import LocalExtendedColorScheme
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.medimate.R

// LocalExtendedColorScheme.current.cyanGreen

@Composable
fun TreatmentsScreen(onHealthDataClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Spacer(Modifier.height(8.dp))

            Text(
                stringResource(R.string.health_title),
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            TreatmentSection()

            Spacer(modifier = Modifier.height(16.dp))

            SymptomsSection()

            Spacer(modifier = Modifier.height(16.dp))

            ViewHealthDataButton(onHealthDataClick)
        }

        FloatingActionButton(
            onClick = { /* Edit medication */ },
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.secondary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 16.dp) // Adds spacing from screen edges
        ) {
            Icon(Icons.Filled.Edit, stringResource(R.string.floating_action_button))
        }
    }
}

@Composable
fun TreatmentSection() {

    Text(
        stringResource(R.string.medication_section_title),
        color = MaterialTheme.colorScheme.primary,
        fontSize = 21.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(modifier = Modifier.height(32.dp))

    TreatmentItem(
        stringResource(R.string.treatment_migraine),
        stringResource(R.string.medication_count_format, 3),
        stringResource(R.string.started_date_format, "1 Jan 2025"),
        10,
        12,
        R.drawable.ic_pill,
        LocalExtendedColorScheme.current.cyanGreen
    )
    TreatmentItem(
        stringResource(R.string.treatment_fever),
        stringResource(R.string.medication_count_format, 2),
        stringResource(R.string.started_date_format, "2 Jan 2025"),
        11,
        13,
        R.drawable.ic_thermometer,
        LocalExtendedColorScheme.current.purple
    )
    TreatmentItem(
        stringResource(R.string.treatment_thyroid_disease),
        stringResource(R.string.medication_count_format, 1),
        stringResource(R.string.started_date_format, "1 Jan 2025"),
        5,
        10,
        R.drawable.ic_thyroid,
        LocalExtendedColorScheme.current.orange
    )
}

@Composable
fun TreatmentItem(
    title: String,
    subtitle: String,
    startDate: String,
    progress: Int,
    total: Int,
    iconRes: Int,
    color: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = color,
            modifier = Modifier
                .size(48.dp)
                .background(color.copy(alpha = 0.2f), shape = CircleShape)
                .padding(12.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, fontSize = 12.sp)
            Text(startDate, fontSize = 12.sp)
        }

        AnimatedCircularProgressIndicator(progress = progress, total = total, color = color)

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            stringResource(R.string.days_format, progress, total),
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.outline,
        )
    }
}

@Composable
fun AnimatedCircularProgressIndicator(
    progress: Int,
    total: Int,
    color: Color
) {
    var animatedProgress by remember { mutableFloatStateOf(0f) }

    // Animate progress when the screen appears
    val animatedValue by animateFloatAsState(
        targetValue = animatedProgress,
        animationSpec = tween(
            durationMillis = 1000,
            easing = FastOutSlowInEasing
        ), // 1-second smooth animation
        label = "progressAnimation"
    )

    // Trigger animation when the composable enters the composition
    LaunchedEffect(progress) {
        animatedProgress = progress / total.toFloat()
    }

    CircularProgressIndicator(
        progress = { animatedValue },
        color = color,
        modifier = Modifier.size(30.dp),
        trackColor = ProgressIndicatorDefaults.circularIndeterminateTrackColor
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SymptomsSection() {
    var isExpanded by remember { mutableStateOf(false) }

    // Animate card height smoothly
    val cardHeight by animateDpAsState(
        targetValue = if (isExpanded) 150.dp else 100.dp,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        label = "cardHeightAnimation"
    )

    Column {
        Text(
            stringResource(R.string.symptoms_section_title),
            color = MaterialTheme.colorScheme.primary,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Collapsable card
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
            ),
            modifier = Modifier
                .size(width = 390.dp, height = cardHeight)
        ) {
            Row {
                Text(
                    stringResource(R.string.how_are_you_feeling),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .padding(8.dp)
                )

                IconButton(onClick = { isExpanded = !isExpanded }) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = "Expand/Collapse"
                    )
                }
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                SymptomChip(stringResource(R.string.symptom_headache), R.drawable.ic_headache)
                SymptomChip(stringResource(R.string.symptom_nausea), R.drawable.ic_nausea)
                SymptomChip(stringResource(R.string.symptom_fever), R.drawable.ic_fever)
                SymptomChip(stringResource(R.string.symptom_sneeze), R.drawable.ic_sneeze)
            }
        }
    }
}

@Composable
fun SymptomChip(label: String, iconRes: Int) {

    var selected by remember { mutableStateOf(false) }

    FilterChip(
        onClick = { selected = !selected },
        label = {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = label,
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        },
        selected = selected,
        leadingIcon = if (selected) {
            {
                Icon(
                    imageVector = Icons.Filled.Done,
                    contentDescription = "Done icon",
                    modifier = Modifier.size(FilterChipDefaults.IconSize)
                )
            }
        } else {
            null
        },
        modifier = Modifier.padding(start = 8.dp)
    )
}

@Composable
fun ViewHealthDataButton(onHealthDataClick: () -> Unit) {

    Button(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        Color.White,
                    )
                ), shape = ButtonDefaults.shape
            )
            .height(ButtonDefaults.MinHeight),
        onClick = onHealthDataClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
    ) {
        Text(stringResource(R.string.view_health_data), fontSize = 18.sp, color = Color.White)
    }
}