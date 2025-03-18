package com.example.medimate.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Height
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Wc
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.medimate.R
import com.example.medimate.model.UserProfile
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(onBackClick: () -> Unit, homeViewModel: HomeViewModel) {
    val userProfile by homeViewModel.userProfile.collectAsState()

    var isEditing by remember { mutableStateOf(false) }

    var name by remember { mutableStateOf(userProfile.name) }
    var email by remember { mutableStateOf(userProfile.email) }
    var password by remember { mutableStateOf(userProfile.password) }
    var confirmPassword by remember { mutableStateOf(userProfile.password) }
    var birthday by remember { mutableStateOf(userProfile.birthday) }
    var weight by remember { mutableStateOf(userProfile.weight) }
    var height by remember { mutableStateOf(userProfile.height) }
    var gender by remember { mutableStateOf(userProfile.gender) }

    var showDatePicker by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf(Instant.now().atZone(ZoneId.systemDefault()).toLocalDate()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
    ) {
        // Top Bar
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(id = R.string.home_back))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(id = R.string.home_profile),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.weight(1f).padding(vertical = 16.dp)
            )

            IconButton(onClick = { isEditing = !isEditing }) {
                Icon(Icons.Filled.Edit, contentDescription = stringResource(id = R.string.home_edit_profile))
            }
        }

        // Scrollable Content inside a Box
        Box(modifier = Modifier.weight(1f)) {
            val scrollState = rememberScrollState()
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
            ) {
                ProfileField(stringResource(id = R.string.home_name), name, isEditing, { name = it }, leadingIcon = Icons.Filled.Person)
                ProfileField(stringResource(id = R.string.home_email), email, isEditing, { email = it }, leadingIcon = Icons.Filled.Email)
                ProfileField(stringResource(id = R.string.home_password), password, isEditing, { password = it }, isPassword = true)
                if (isEditing) {
                    ProfileField(
                        stringResource(id = R.string.home_password_confirmation),
                        confirmPassword,
                        isEditing,
                        { confirmPassword = it },
                        isPassword = true
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))

                // Demographics Section
                Text(
                    text = stringResource(id = R.string.home_demographics),
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                // Birthday Field with Date Picker
                ProfileField(
                    label = stringResource(id = R.string.home_birthday),
                    value = birthday,
                    isEditing = isEditing,
                    onValueChange = { birthday = it },
                    leadingIcon = Icons.Filled.Cake,
                    trailingIcon = Icons.Filled.CalendarMonth,
                    onTrailingIconClick = { showDatePicker = true }
                )

                ProfileField(stringResource(id = R.string.home_weight), weight, isEditing, { weight = it }, leadingIcon = Icons.Filled.FitnessCenter, keyboardType = KeyboardType.Number)
                ProfileField(stringResource(id = R.string.home_height), height, isEditing, { height = it }, leadingIcon = Icons.Filled.Height, keyboardType = KeyboardType.Number)
                ProfileField(
                    label = stringResource(id = R.string.home_gender),
                    value = gender,
                    isEditing = isEditing,
                    onValueChange = { gender = it },
                    leadingIcon = Icons.Filled.Wc,
                    isDropdown = true,
                    dropdownOptions = listOf(stringResource(id = R.string.home_female), stringResource(id = R.string.home_male))
                )

                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        // The "Update" button remains fixed at the bottom
        if (isEditing) {
            Button(
                onClick = {
                    isEditing = false
                    homeViewModel.updateUserProfile(
                        UserProfile(name, email, password, birthday, weight, height, gender)
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.inversePrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(id = R.string.home_update))
            }
        }
    }

    // Date Picker Dialog
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let {
                        selectedDate = Instant.ofEpochMilli(it)
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                        birthday = selectedDate.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))
                    }
                    showDatePicker = false
                }) {
                    Text(stringResource(id = R.string.home_ok))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(stringResource(id = R.string.home_cancel))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

@Composable
fun ProfileField(
    label: String,
    value: String,
    isEditing: Boolean,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    onTrailingIconClick: (() -> Unit)? = null,
    isDropdown: Boolean = false,
    dropdownOptions: List<String> = emptyList()
) {
    var passwordVisible by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.outline
        )

        if (isEditing) {
            if (isDropdown) {
                Box {
                    OutlinedTextField(
                        value = value,
                        onValueChange = onValueChange,
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = if (leadingIcon != null) {
                            { Icon(imageVector = leadingIcon, contentDescription = null) }
                        } else null,
                        trailingIcon = {
                            IconButton(onClick = { expanded = true }) {
                                Icon(imageVector = Icons.Filled.ArrowDropDown, contentDescription = null)
                            }
                        },
                        maxLines = 1,
                        keyboardOptions = KeyboardOptions.Default.copy(
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { keyboardController?.hide() }
                        )
                    )
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        dropdownOptions.forEach { option ->
                            DropdownMenuItem(
                                onClick = {
                                    onValueChange(option)
                                    expanded = false
                                },
                                text = { Text(option) }
                            )
                        }
                    }
                }
            } else {
                OutlinedTextField(
                    value = value,
                    onValueChange = onValueChange,
                    keyboardOptions = KeyboardOptions.Default.copy(
                        keyboardType = keyboardType,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = { keyboardController?.hide() }
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = if (leadingIcon != null) {
                        { Icon(imageVector = leadingIcon, contentDescription = null) }
                    } else null,
                    trailingIcon = when {
                        isPassword -> {
                            {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        imageVector = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                        contentDescription = stringResource(id = R.string.home_toggle_password_visibility)
                                    )
                                }
                            }
                        }
                        trailingIcon != null && onTrailingIconClick != null -> {
                            {
                                IconButton(onClick = onTrailingIconClick) {
                                    Icon(imageVector = trailingIcon, contentDescription = null)
                                }
                            }
                        }
                        else -> null
                    },
                    visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
                    maxLines = 1
                )
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isPassword) stringResource(id = R.string.home_hide_password) else value,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}