package com.compose.themovie.core.presentation.ui.indicator

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.abs


@Composable
fun DotIndicator(
    modifier: Modifier = Modifier,
    range: Float = 0f,
    count: Int = 3,
    radius: Dp = 5.dp,
    padding: Int = 8,
    offset: Int = 8,
    colors: IndicatorColor.Colors = IndicatorColor.defaultColors
) {
    val height = (radius) * 2
    val width = (count * radius.value) + (count * padding) + padding

    Canvas(
        modifier = modifier
            .size(
                height = height,
                width = width.dp
            ),
        onDraw = {
            var x = 0f
            repeat(count) { i ->
                var p = 1 - (abs(i - range))
                if (p > 1 || p < 0) p = 0f

                val color = if(abs(i - range) < .5f) colors.activeDotColor else colors.dotColor

                x = x + (radius.toPx() + (offset * p)) + padding
                this.drawCircle(
                    color = color,
                    radius = radius.toPx() + (offset * p),
                    center = Offset(x, radius.toPx())
                )
                x = x + (radius.toPx() + (offset * p)) + padding
            }

        })
}