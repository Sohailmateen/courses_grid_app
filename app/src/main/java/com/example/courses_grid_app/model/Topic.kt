package com.example.courses_grid_app.model
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
data class Topic (
    @StringRes val textResourceId: Int,
    val courseCount: Int,
    @DrawableRes val imageResourceId: Int
)