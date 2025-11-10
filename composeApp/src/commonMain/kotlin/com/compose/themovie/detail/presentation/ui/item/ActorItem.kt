package com.compose.themovie.detail.presentation.ui.item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.compose.themovie.core.presentation.theme.appTypography
import com.compose.themovie.core.presentation.theme.customColorScheme
import com.compose.themovie.core.presentation.ui.Image
import com.compose.themovie.detail.domain.model.ActorEntity

@Composable
fun ActorItem(actor: ActorEntity) {
    val theme = MaterialTheme.customColorScheme
    val typography = MaterialTheme.appTypography
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            modifier = Modifier
                .width(75.dp)
                .aspectRatio(1f)
                .clip(CircleShape),
            url = actor.profile
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = actor.name,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            style = typography.caption,
            color = theme.text
        )
    }
}