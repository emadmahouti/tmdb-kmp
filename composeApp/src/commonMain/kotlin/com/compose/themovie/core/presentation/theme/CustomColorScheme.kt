package com.compose.themovie.core.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import kotlin.invoke

data class CustomColorScheme(
    val primary: Color = Color.Unspecified,
    val primary20: Color = Color.Unspecified,
    val primary30: Color = Color.Unspecified,
    val primary40: Color = Color.Unspecified,
    val primary50: Color = Color.Unspecified,
    val surface: Color = Color.Unspecified,
    val surface20: Color = Color.Unspecified,
    val surface30: Color = Color.Unspecified,
    val text: Color = Color.Unspecified,
    val secondaryText: Color = Color.Unspecified
)

fun lightCustomColorScheme() = CustomColorScheme()

fun darkCustomColorScheme() = CustomColorScheme(
    primary = Color(0xFFE80950),
    primary20 = Color(0xFFEF4161),
    primary30 = Color(0xFFF46073),
    primary40 = Color(0xFFF97A86),
    primary50 = Color(0xFFFD9199),
    surface = Color(0xFF212121),
    surface20 = Color(0xFF282828),
    surface30 = Color(0xFF3F3F3F),
    text = Color(0xFFFFFFFF),
    secondaryText = Color(0xFF717171)
)


val LocalCustomColor = compositionLocalOf { lightCustomColorScheme() }

val MaterialTheme.customColorScheme
    @Composable
    @ReadOnlyComposable
    get() = LocalCustomColor.current