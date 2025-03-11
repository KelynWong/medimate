package com.example.medimate.ui.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SignUpScreen(
    onBackClick: () -> Unit,
    onSignUpSuccess: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var termsAccepted by remember { mutableStateOf(false) }
    val (showTermsDialog, setShowTermsDialog) = remember { mutableStateOf(false) }
    val (showPrivacyDialog, setShowPrivacyDialog) = remember { mutableStateOf(false) }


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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }

        Text(
            text = "Sign Up",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 32.dp)
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("Enter your name") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
            singleLine = true
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("Enter your email") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            placeholder = { Text("Enter your password") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = if (passwordVisible) "Hide password" else "Show password"
                    )
                }
            },
            singleLine = true,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation()
        )

        Row (
            modifier = Modifier.padding(vertical = 16.dp)
        ) {
            Checkbox(
                checked = termsAccepted,
                onCheckedChange = { termsAccepted = it }
            )
            FlowRow(
                modifier = Modifier,
            ) {
                Text("I agree to the ", modifier = Modifier.padding(start = 8.dp))
                Text(
                    text = "Terms of Service",
                    color = MaterialTheme.colorScheme.tertiary,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable {
                        setShowTermsDialog(true)
                    }
                )
                Text(" and ")
                Text(
                    text = "Privacy Policy",
                    color = MaterialTheme.colorScheme.tertiary,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable {
                        setShowPrivacyDialog(true)
                    }
                )
            }
        }


        if (showTermsDialog) {
            AlertDialog(
                onDismissRequest = { setShowTermsDialog(false) },
                title = { Text("Terms of Service") },
                text = {
                    Box(
                        modifier = Modifier
                            .heightIn(max = 300.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(termsContent)
                    }
                },
                confirmButton = {
                    Button(
                        onClick = { setShowTermsDialog(false) }
                    ) {
                        Text("OK")
                    }
                }
            )
        }

        if (showPrivacyDialog) {
            AlertDialog(
                onDismissRequest = { setShowPrivacyDialog(false) },
                title = { Text("Privacy Policy") },
                text = {
                    Box(
                        modifier = Modifier
                            .heightIn(max = 300.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Text(privacyContent)
                    }
                },
                confirmButton = {
                    Button(
                        onClick = { setShowPrivacyDialog(false) }
                    ) {
                        Text("OK")
                    }
                }
            )
        }

        Button(
            onClick = onSignUpSuccess,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = termsAccepted
        ) {
            Text("Sign Up", fontSize = 18.sp)
        }
    }
}

@Preview
@Composable
fun PreviewSignUpScreen() {
    SignUpScreen(onBackClick = { },
        onSignUpSuccess = { })
}