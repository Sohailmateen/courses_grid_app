package com.example.courses_grid_app.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Affirmation (
    @StringRes val textResourceId: Int,
    @DrawableRes val imageResourceId: Int
)