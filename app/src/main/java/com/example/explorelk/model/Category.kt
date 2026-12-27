package com.example.explorelk.model

data class Category(
    val id: String,
    val name: String,
    val iconResId: Int,
    val count: Int,
    var isSelected: Boolean = false
)