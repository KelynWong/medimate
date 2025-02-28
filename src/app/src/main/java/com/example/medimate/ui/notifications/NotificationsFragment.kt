package com.example.medimate.ui.notifications

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import com.example.medimate.R
import com.example.medimate.ui.theme.MediMateTheme

/*
TODO for this screen:

find out why drawables arent working

Clean up the fonts.

 */

class NotificationsFragment : Fragment() {

//    private var notificationsViewModel: NotificationsViewModel

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
//        val homeDataRepository = HomeDataRepository()
//        notificationsViewModel = NotificationsViewModel(homeDataRepository)

        val composeView = ComposeView(requireContext()).apply {
            setContent {
                MediMateTheme {
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = 72.dp)
                    ) {
//                        TreatmentsScreen(notificationsViewModel)
                        TreatmentsScreen()
                    }
                }
            }
        }

        return composeView
    }
}

@Composable
fun TreatmentsScreen(
//    notificationsViewModel: NotificationsViewModel
) {
//    Scaffold(
//        floatingActionButton = {
//            FloatingActionButton(
//                onClick = { /* Handle click */ },
//                containerColor = Color(0xFF3B82F6)
//            ) {
//                Icon(Icons.Filled.Add, contentDescription = "Add Treatment", tint = Color.White)
//            }
//        }
//    ) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text("Treatments", fontSize = 22.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(8.dp))

        TreatmentItem(
            "Migraine",
            "1 medication",
            "20 qty remaining",
            10,
            12,
            R.drawable.ic_pill,
            Color(0xFF34D399)
        )
        TreatmentItem(
            "Fever",
            "1 medication",
            "20 qty remaining",
            11,
            13,
            R.drawable.ic_thermometer,
            Color(0xFF8B5CF6)
        )
        TreatmentItem(
            "Thyroid disease",
            "2 medication",
            "20 qty remaining",
            5,
            10,
            R.drawable.ic_thyroid,
            Color(0xFFEC6B56)
        )

        Spacer(modifier = Modifier.height(16.dp))

        SymptomsSection()

        Spacer(modifier = Modifier.height(16.dp))

        ViewHealthDataButton()
    }
//    }
}

@Composable
fun TreatmentItem(
    title: String,
    subtitle: String,
    quantity: String,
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
            Text(title, fontWeight = FontWeight.Bold)
            Text(subtitle, fontSize = 12.sp, color = Color.Gray)
            Text(quantity, fontSize = 12.sp, color = Color.Gray)
        }

        CircularProgressIndicator(
            progress = { progress / total.toFloat() },
            color = color,
            modifier = Modifier.size(24.dp),
            trackColor = ProgressIndicatorDefaults.circularIndeterminateTrackColor,
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text("$progress / $total days", fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun SymptomsSection() {
    Column {
        Text("Symptoms", fontWeight = FontWeight.Bold, color = Color(0xFF3B82F6), fontSize = 18.sp)
        Text("How are you feeling today?", fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            SymptomChip("Headache", R.drawable.ic_headache, Color(0xFFFFC107))
            Spacer(modifier = Modifier.width(8.dp))
            SymptomChip("Nausea", R.drawable.ic_nausea, Color(0xFF34D399))
        }
    }
}

@Composable
fun SymptomChip(label: String, iconRes: Int, color: Color) {
    Row(
        modifier = Modifier
            .background(color.copy(alpha = 0.2f), shape = RoundedCornerShape(20.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = label,
//            tint = color,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun ViewHealthDataButton() {
    Button(
        onClick = { /* Navigate to health data */ },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(Color(0xFF3B82F6))
    ) {
        Text("View Health Data", fontSize = 16.sp, color = Color.White)
    }
}