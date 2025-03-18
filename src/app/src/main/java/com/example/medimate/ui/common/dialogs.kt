package com.example.medimate.ui.common

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.medimate.R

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
            Button(
                onClick = onDismissRequest,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.inversePrimary),
            ) {
                Text(stringResource(id = R.string.home_ok))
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
    InfoDialog(
        title = stringResource(id = R.string.home_terms_of_service),
        content = stringResource(id = R.string.terms_content),
        onDismissRequest = onDismissRequest,
        icon = Icons.Outlined.Description
    )
}

@Composable
fun PrivacyDialog(onDismissRequest: () -> Unit) {
    InfoDialog(
        title = stringResource(id = R.string.home_privacy_policy),
        content = stringResource(id = R.string.privacy_content),
        onDismissRequest = onDismissRequest,
        icon = Icons.Outlined.Shield
    )
}

