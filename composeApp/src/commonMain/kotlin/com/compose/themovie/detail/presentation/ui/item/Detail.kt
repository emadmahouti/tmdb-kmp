package com.compose.themovie.detail.presentation.ui.item

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.HorizontalAlignmentLine
import androidx.compose.ui.unit.dp
import com.compose.themovie.core.presentation.theme.appTypography
import com.compose.themovie.core.presentation.theme.customColorScheme
import com.compose.themovie.detail.domain.model.DetailEntity

@Composable
fun Detail(modifier: Modifier, detail: List<DetailEntity>) {
    val theme = MaterialTheme.customColorScheme
    val typography = MaterialTheme.appTypography
    Row(
        modifier = modifier
            .height(IntrinsicSize.Min)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        detail.mapIndexed { index, item ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    style = typography.titleMedium,
                    text = item.value,
                    color = theme.text)
                Text(
                    style = typography.subtitle1,
                    text = item.name,
                    color = theme.secondaryText)
            }
            if (index < detail.size - 1)
                VerticalDivider(
                    modifier =
                        Modifier
                            .width(1.dp)
                            .fillMaxHeight(),
                    color = theme.secondaryText
                )
        }

    }
}