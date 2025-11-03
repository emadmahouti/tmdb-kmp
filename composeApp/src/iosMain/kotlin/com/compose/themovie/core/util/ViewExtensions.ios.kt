package com.compose.themovie.core.util
import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumber
import platform.Foundation.NSNumberFormatterDecimalStyle

actual fun Float.format(pattern: String): String {
    val formatter = NSNumberFormatter().apply {
        numberStyle = NSNumberFormatterDecimalStyle
        positiveFormat = pattern
    }
    return formatter.stringFromNumber(this as NSNumber) ?: this.toString()
}