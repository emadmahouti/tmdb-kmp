package com.compose.themovie.core.presentation.ui.screenState

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.compose.themovie.core.domain.model.UIState
import com.compose.themovie.core.presentation.theme.customColorScheme


@Composable
fun BoxScope.LoadingScreen(modifier: Modifier) {
    DotLoading(modifier.align(Alignment.Center))
}

@Composable
fun BoxScope.NoDataScreen(modifier: Modifier) {
    val theme = MaterialTheme.customColorScheme
    Text(
        text = "No Data",
        color = theme.text,
        modifier = Modifier
            .align(Alignment.Center)
    )
}


@Composable
fun BoxScope.FailureScreen(modifier: Modifier) {
    val theme = MaterialTheme.customColorScheme
        Text(
            text = "Error",
            color = theme.text,
            modifier = Modifier
                .align(Alignment.Center)
        )
}


@Composable
fun ContainerScreen(
    state: UIState,
    modifier: Modifier = Modifier,
    loading: @Composable (BoxScope.() -> Unit)? = { LoadingScreen(Modifier) },
    failure: @Composable (BoxScope.() -> Unit)? = { FailureScreen(Modifier) },
    noData: @Composable (BoxScope.() -> Unit)? = { NoDataScreen(Modifier) },
    content: @Composable (BoxScope.() -> Unit)? = null,
) {
    Box(modifier = modifier.background(MaterialTheme.customColorScheme.surface)) {
        when (state) {
            is UIState.Fetching -> {
                if (state.isLoading) {
                    loading?.invoke(this)
                } else {
                    content?.invoke(this)
                }
            }

            is UIState.Failure -> failure?.invoke(this)
            UIState.NoData -> noData?.invoke(this)
        }
    }
}