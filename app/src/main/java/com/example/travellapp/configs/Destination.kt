package com.example.travellapp.configs

import androidx.annotation.DrawableRes

data class Destination(
    val id: Int,
    val title: String,
    val subtitle: String,
    val rating: Float,
    @DrawableRes val imageResId: Int
)