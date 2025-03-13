package com.example.medimate.ui.common

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.Alignment
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun InfoDialog(
    title: String,
    content: String,
    onDismissRequest: () -> Unit,
    icon: ImageVector? = null
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (icon != null) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            modifier = Modifier.size(35.dp).padding(end = 8.dp)
                        )
                    }
                    Text(title)
                }
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        },
        text = {
            Column {
                Box(
                    modifier = Modifier
                        .heightIn(max = 300.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(content)
                }
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        },
        confirmButton = {
            Button(onClick = onDismissRequest) {
                Text("OK")
            }
        },
        shape = RoundedCornerShape(8.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier
            .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(8.dp)),
        tonalElevation = 8.dp
    )
}

@Composable
fun TermsDialog(onDismissRequest: () -> Unit) {
    val termsContent = "1. Acceptance of Terms\n" +
            "By accessing or using our service, you agree to be bound by these Terms.\n\n" +
            "2. Use of Service\n" +
            "You agree to use the service only for lawful purposes and in accordance with these Terms.\n\n" +
            "3. User Accounts\n" +
            "You are responsible for maintaining the confidentiality of your account information.\n\n" +
            "4. Intellectual Property\n" +
            "All content and materials available through our service are protected by intellectual property rights.\n\n" +
            "5. Limitation of Liability\n" +
            "We shall not be liable for any indirect, incidental, special, or consequential damages."

    InfoDialog(
        title = "Terms of Service",
        content = termsContent,
        onDismissRequest = onDismissRequest,
        icon = Icons.Outlined.Description
    )
}

@Composable
fun PrivacyDialog(onDismissRequest: () -> Unit) {
    val privacyContent = "1. Information Collection\n" +
            "We collect personal information that you provide to us, such as name, email address, and usage data.\n\n" +
            "2. Use of Information\n" +
            "We use collected information to provide and improve our services, communicate with you, and ensure security.\n\n" +
            "3. Information Sharing\n" +
            "We do not sell or rent your personal information to third parties without your consent.\n\n" +
            "4. Data Security\n" +
            "We implement appropriate security measures to protect your personal information.\n\n" +
            "5. Your Rights\n" +
            "You have the right to access, correct, or delete your personal information."

    InfoDialog(
        title = "Privacy Policy",
        content = privacyContent,
        onDismissRequest = onDismissRequest,
        icon = Icons.Outlined.Shield
    )
}

