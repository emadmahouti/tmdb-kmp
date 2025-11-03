package com.compose.themovie.core.presentation.ui.screenState

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.compose.themovie.core.presentation.ui.indicator.DotIndicator

@Composable
fun DotLoading(
    modifier: Modifier,
    radius: Dp = 8.dp,
    padding: Int = 10,
    offset: Int = 10,
) {
    val count = 3
    val floatAnimation = rememberInfiniteTransition()
        .animateFloat(
            initialValue = -1f,
            targetValue = count.toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(1000, delayMillis = 400, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            )
        )

    DotIndicator(
        modifier = modifier,
        count = count,
        range = floatAnimation.value,
        radius = radius,
        padding = padding,
        offset = offset
    )
}