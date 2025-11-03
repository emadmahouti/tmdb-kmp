package com.compose.themovie.core.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.rememberAsyncImagePainter


@Composable
fun Image(
    modifier: Modifier,
    url: String?,
    placeholder: Painter? = null,
    error: Painter? = null,
    scale: ContentScale = ContentScale.Crop
) {
    AsyncImage(
        model = url,
//        imageLoader = imageLoader,
        placeholder = placeholder,
        error = error,
        contentScale = scale,
        contentDescription = null,
        modifier = modifier,
    )
}