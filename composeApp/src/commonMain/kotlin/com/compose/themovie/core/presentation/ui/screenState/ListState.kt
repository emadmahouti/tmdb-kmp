package com.compose.themovie.core.presentation.ui.screenState

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.compose.themovie.core.domain.model.UIState
import com.compose.themovie.core.presentation.theme.customColorScheme

@Composable
fun LoadingItem(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        DotLoading(modifier = Modifier, radius = 4.dp, padding = 6, offset = 6)
    }
}
@Composable
fun FailureItem(modifier: Modifier) {
    val theme = MaterialTheme.customColorScheme
    Text(
        modifier = modifier.fillMaxWidth(),
        text = "Error",
        color = theme.text,
        textAlign = TextAlign.Center
    )
}


fun LazyListScope.state(
    state: UIState,
    content: @Composable (() -> Unit)? = null,
    loading: @Composable () -> Unit = { LoadingItem(modifier = Modifier) },
    failure: @Composable () -> Unit = { FailureItem(modifier = Modifier) },
) {
    item() {
        when (state) {
            is UIState.Fetching -> {
                if (state.isLoading) {
                    loading()
                } else {
                    content?.invoke()
                }
            }

            is UIState.Failure -> failure()
            UIState.NoData -> {
                return@item
            }
        }
    }
}

fun LazyGridScope.state(
    state: UIState,
    loading: @Composable () -> Unit = { LoadingItem(modifier = Modifier) },
    failure: @Composable () -> Unit = { FailureItem(modifier = Modifier) },
) {
    item(span = { GridItemSpan(this.maxLineSpan) }) {
        when (state) {
            is UIState.Fetching -> {
                if (state.isLoading) {
                    loading()
                } else {
                    return@item
                }
            }

            is UIState.Failure -> failure()
            UIState.NoData -> {
                return@item
            }
        }
    }
}