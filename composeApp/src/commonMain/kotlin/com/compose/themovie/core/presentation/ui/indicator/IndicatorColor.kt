package com.compose.themovie.core.presentation.ui.indicator

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.compose.themovie.core.presentation.theme.CustomColorScheme
import com.compose.themovie.core.presentation.theme.customColorScheme

object IndicatorColor {

    data class Colors(
        val activeDotColor: Color = Color.Unspecified,
        val dotColor: Color = Color.Unspecified,
    )

    val defaultColors
        @Composable
        get() = MaterialTheme.customColorScheme.indicatorColor()

    private fun CustomColorScheme.indicatorColor() = Colors(
        activeDotColor = primary,
        dotColor = secondaryText
    )
}