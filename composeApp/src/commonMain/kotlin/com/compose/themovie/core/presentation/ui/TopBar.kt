package com.compose.themovie.core.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.compose.themovie.core.presentation.theme.appTypography
import com.compose.themovie.core.presentation.theme.customColorScheme

@Composable
fun TopBar(
    modifier: Modifier = Modifier,
    end: @Composable (RowScope.() -> Unit)? = null,
    start: @Composable (RowScope.() -> Unit)? = null,
    content: @Composable (BoxScope.() -> Unit)?,
) {
    val typography = MaterialTheme.appTypography
    val color = MaterialTheme.customColorScheme

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(paddingValues = PaddingValues(vertical = 16.dp))
            .background(color.surface)
            .then(modifier),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.Start),
            content = { start?.invoke(this) }
        )
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(paddingValues = PaddingValues(horizontal = 4.dp)),
            content = {
                CompositionLocalProvider(
                    LocalTextStyle provides typography.h3.copy(color = color.text)
                ) {
                    content?.invoke(this)
                }
            }
        )
        Row(
            modifier = Modifier
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
            content = { end?.invoke(this) }
        )
    }

}