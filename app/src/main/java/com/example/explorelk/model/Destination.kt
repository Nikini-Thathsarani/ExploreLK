package com.example.explorelk.model

import java.io.Serializable

data class Destination(
    val id: String,
    val title: String,
    val category: String,
    val location: String,
    val rating: Double,
    val reviewCount: Int,
    val shortDescription: String,
    val fullDescription: String,
    val imageResId: Int,
    val isFeatured: Boolean = false,
    val isPopular: Boolean = false,
    val bestTime: String = "Year-round",
    val entryFee: String = "Free",
    val openingHours: String = "Open 24 Hours",
    val highlights: List<String> = emptyList(),
    var isFavorite: Boolean = false
) : Serializable