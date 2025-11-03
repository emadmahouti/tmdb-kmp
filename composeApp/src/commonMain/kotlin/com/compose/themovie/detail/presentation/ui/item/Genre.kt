package com.compose.themovie.detail.presentation.ui.item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.compose.themovie.core.presentation.theme.appTypography
import com.compose.themovie.core.presentation.theme.customColorScheme
import com.compose.themovie.detail.domain.model.GenreEntity

@Composable
fun Genre(modifier: Modifier, data: List<GenreEntity>) {
    val theme = MaterialTheme.customColorScheme
    val typography = MaterialTheme.appTypography
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        data.map { item ->
            Spacer(
                modifier = Modifier
                    .padding(4.dp)
                    .size(6.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(color = theme.primary)

            )
            Text(
                text = item.name,
                style = typography.labelLarge.copy(fontSize = 15.sp),
                color = theme.secondaryText)
            Spacer(modifier = Modifier.width(6.dp))
        }
    }
}