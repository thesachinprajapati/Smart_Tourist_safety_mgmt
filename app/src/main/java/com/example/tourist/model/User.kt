package com.example.tourist.model

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val digitalId: String = "", // Simulated blockchain hash
    val emergencyContacts: List<String> = emptyList()
)
