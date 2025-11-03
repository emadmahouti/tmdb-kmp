package com.compose.themovie.core.util

import java.text.DecimalFormat

actual fun Float.format(pattern: String): String {
    return DecimalFormat(pattern).format(this)
}