package com.example.medimate.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.medimate.BaseActivity
import com.example.medimate.R
import com.example.medimate.ui.achievements.AchievementScreen
import com.example.medimate.ui.common.InfoDialog
import com.example.medimate.ui.common.PrivacyDialog
import com.example.medimate.ui.common.TermsDialog

@Composable
fun SettingsScreen(navController: NavController, homeViewModel: HomeViewModel) {
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showAppInfoDialog by remember { mutableStateOf(false) }
    val selectedLanguage by homeViewModel.selectedLanguage.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top Bar
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(id = R.string.home_back))
        }

        Text(
            text = stringResource(id = R.string.home_settings),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(vertical = 16.dp),
        )

        // Settings Items
        val settingsItems = listOf(
            Pair(stringResource(id = R.string.home_profile), Icons.Outlined.Person),
            Pair(stringResource(id = R.string.home_reminders), Icons.Outlined.Notifications),
            Pair(stringResource(id = R.string.home_language), Icons.Outlined.Language)
        )

        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp))
        ) {
            Column {
                val profileTitle = stringResource(id = R.string.home_profile)
                val remindersTitle = stringResource(id = R.string.home_reminders)
                val languageTitle = stringResource(id = R.string.home_language)

                settingsItems.forEach { (title, icon) ->
                    SettingsItem(title, icon) {
                        when (title) {
                            profileTitle -> navController.navigate("profile")
                            remindersTitle -> navController.navigate("reminders")
                            languageTitle -> showLanguageDialog = true
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = stringResource(id = R.string.home_information),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.outline,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        val infoItems = listOf(
            Pair(stringResource(id = R.string.home_about_app), Icons.Outlined.Info),
            Pair(stringResource(id = R.string.home_terms_of_service), Icons.Outlined.Description),
            Pair(stringResource(id = R.string.home_privacy_policy), Icons.Outlined.Shield)
        )

        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp))
        ) {
            Column {
                val aboutAppTitle = stringResource(id = R.string.home_about_app)
                val termsAndServiceTitle = stringResource(id = R.string.home_terms_of_service)
                val privacyPolicyTitle = stringResource(id = R.string.home_privacy_policy)

                infoItems.forEach { (title, icon) ->
                    SettingsItem(title, icon) {
                        when (title) {
                            aboutAppTitle -> showAppInfoDialog = true
                            termsAndServiceTitle -> showTermsDialog = true
                            privacyPolicyTitle -> showPrivacyDialog = true
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        TextButton(
            onClick = { /* Handle Sign Out */ },
            modifier = Modifier
                .fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.errorContainer),
        ) {
            Text(text = stringResource(id = R.string.home_sign_out), color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(4.dp))

        TextButton(
            onClick = { /* Handle Delete Account */ },
            modifier = Modifier
                .fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.errorContainer),
        ) {
            Text(text = stringResource(id = R.string.home_delete_account), color = MaterialTheme.colorScheme.error)
        }
    }

    if (showLanguageDialog) {
        LanguageSelectionDialog(
            currentLanguage = selectedLanguage,
            onDismissRequest = { showLanguageDialog = false },
            onLanguageSelected = { newLanguage ->
                homeViewModel.setLanguage(newLanguage)
                (context as? BaseActivity)?.recreateActivity()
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
    val appInfoContent = stringResource(id = R.string.home_app_info_content)

    InfoDialog(
        title = stringResource(id = R.string.home_about_app),
        content = appInfoContent,
        onDismissRequest = onDismissRequest,
        icon = Icons.Outlined.Info
    )
}

@Composable
fun LanguageSelectionDialog(
    currentLanguage: String,
    onDismissRequest: () -> Unit,
    onLanguageSelected: (String) -> Unit
) {
    val languages = listOf("English", "Chinese", "Spanish")
    val selectedLanguage = remember { mutableStateOf(currentLanguage) }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = {
            Column {
                Text(stringResource(id = R.string.home_select_language))
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        },
        text = {
            Column {
                languages.forEach { language ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                selectedLanguage.value = language
                            },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedLanguage.value == language,
                            onClick = { selectedLanguage.value = language }
                        )
                        Text(text = language)
                    }
                }
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onLanguageSelected(selectedLanguage.value)
                    onDismissRequest()
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.inversePrimary),) {
                Text(stringResource(id = R.string.home_ok))
            }
        },
        dismissButton = {
            Button(
                onClick = onDismissRequest,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.inversePrimary),
            ) {
                Text(stringResource(id = R.string.home_cancel))
            }
        },
        shape = RoundedCornerShape(8.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier
            .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)),
        tonalElevation = 8.dp
    )
}