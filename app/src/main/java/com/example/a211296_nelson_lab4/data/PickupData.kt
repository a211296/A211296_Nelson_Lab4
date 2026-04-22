package com.example.a211296_nelson_lab4.data

    data class PickupData(
        val categories: List<String>,
        val kg: String,
        val slot: String,
        val status: String = "Pending"
    )
