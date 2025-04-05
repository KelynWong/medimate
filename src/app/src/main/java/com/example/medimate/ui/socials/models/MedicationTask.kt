package com.example.medimate.ui.socials.models

data class MedicationTask(
    val id: String,
    val medicationName: String,
    val dosage: String,
    val timeOfDay: String,
    val isCompleted: Boolean = false
) 