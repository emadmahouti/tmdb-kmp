package com.compose.themovie.core.util

import androidx.compose.foundation.pager.PagerState
import kotlin.math.absoluteValue

expect fun Float.format(pattern : String = "0.0"): String