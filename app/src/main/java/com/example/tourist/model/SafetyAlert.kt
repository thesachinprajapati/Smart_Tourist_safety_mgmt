package com.example.tourist.model

data class SafetyAlert(
    val title: String = "",
    val description: String = "",
    val type: String = "INFO", // INFO, WARNING, DANGER
    val timestamp: Long = 0
)
