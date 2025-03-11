package com.example.medimate.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.medimate.ui.common.TermsDialog
import com.example.medimate.ui.common.PrivacyDialog
import com.example.medimate.ui.common.InfoDialog

@Composable
fun SettingsScreen(navController: NavController) {
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showAppInfoDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top Bar
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }

        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(vertical = 16.dp),
        )

        // Settings Items
        val settingsItems = listOf(
            Pair("Profile", Icons.Outlined.Person),
            Pair("Reminders", Icons.Outlined.Notifications),
            Pair("Language", Icons.Outlined.Language)
        )

        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp))
        ) {
            Column {
                settingsItems.forEach { (title, icon) ->
                    SettingsItem(title, icon) {
                        when (title) {
                            "Profile" -> navController.navigate("profile")
                            "Reminders" -> navController.navigate("reminders")
                            "Language" -> showLanguageDialog = true
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Information",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.outline
        )

        val infoItems = listOf(
            Pair("About App", Icons.Outlined.Info),
            Pair("Terms of Service", Icons.Outlined.Description),
            Pair("Privacy Policy", Icons.Outlined.Shield)
        )

        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp))
        ) {
            Column {
                infoItems.forEach { (title, icon) ->
                    SettingsItem(title, icon) {
                        when (title) {
                            "About App" -> showAppInfoDialog = true
                            "Terms of Service" -> showTermsDialog = true
                            "Privacy Policy" -> showPrivacyDialog = true
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        TextButton(
            onClick = { /* Handle Sign Out */ },
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.errorContainer)
        ) {
            Text(text = "Sign Out", color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(
            onClick = { /* Handle Delete Account */ },
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.errorContainer)
        ) {
            Text(text = "Delete Account", color = MaterialTheme.colorScheme.error)
        }
    }

    if (showLanguageDialog) {
        LanguageSelectionDialog(
            onDismissRequest = { showLanguageDialog = false },
            onLanguageSelected = { selectedLanguage ->
                // Handle language selection
            }
        )
    }

    if (showTermsDialog) {
        TermsDialog(onDismissRequest = { showTermsDialog = false })
    }

    if (showPrivacyDialog) {
        PrivacyDialog(onDismissRequest = { showPrivacyDialog = false })
    }

    if (showAppInfoDialog) {
        AppInfoDialog(onDismissRequest = { showAppInfoDialog = false })
    }
}

@Composable
fun SettingsItem(title: String, icon: ImageVector, onClick: () -> Unit = {}) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = title, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = title, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun AppInfoDialog(onDismissRequest: () -> Unit) {
    val appInfoContent = "MediMate is an AI powered mobile application designed to support individuals on short-term or long-term medication. " +
            "It helps users stay on track with smart medication reminders, motivates adherence through gamified rewards, and simplifies health management with tracking. " +
            "The AI-powered chatbot provides instant medical assistance, while the community feature fosters accountability and support.\n\n" +
            "Version: 1.0.0\n" +
            "Developed by: Kelyn Wong, Gabriel Wong, Soh Yao Hui, Clara Tan"

    InfoDialog(
        title = "About App",
        content = appInfoContent,
        onDismissRequest = onDismissRequest,
        icon = Icons.Outlined.Info
    )
}

@Composable
fun LanguageSelectionDialog(
    onDismissRequest: () -> Unit,
    onLanguageSelected: (String) -> Unit
) {
    val languages = listOf("English", "Chinese", "Spanish")
    val selectedLanguage = remember { mutableStateOf(languages[0]) }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text("Select Language") },
        text = {
            Column {
                languages.forEach { language ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedLanguage.value = language
                            }
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedLanguage.value == language,
                            onClick = { selectedLanguage.value = language }
                        )
                        Text(text = language)
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = {
                onLanguageSelected(selectedLanguage.value)
                onDismissRequest()
            }) {
                Text("OK")
            }
        },
        dismissButton = {
            Button(onClick = onDismissRequest) {
                Text("Cancel")
            }
        }
    )
}