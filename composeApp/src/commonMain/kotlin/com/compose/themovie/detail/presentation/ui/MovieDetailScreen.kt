package com.compose.themovie.detail.presentation.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.compose.themovie.core.presentation.theme.appTypography
import com.compose.themovie.core.presentation.theme.customColorScheme
import com.compose.themovie.core.presentation.ui.indicator.DotIndicator
import com.compose.themovie.core.presentation.ui.Image
import com.compose.themovie.core.presentation.ui.screenState.ContainerScreen
import com.compose.themovie.detail.domain.model.ActorEntity
import com.compose.themovie.detail.presentation.MovieDetailViewModel
import com.compose.themovie.detail.presentation.intent.MovieDetailState
import com.compose.themovie.detail.presentation.ui.item.ActorItem
import com.compose.themovie.detail.presentation.ui.item.Detail
import com.compose.themovie.detail.presentation.ui.item.Genre
import com.compose.themovie.detail.presentation.ui.item.StarBadge
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun MovieDetailScreen(movieId: Int) {
    val viewModel: MovieDetailViewModel = koinViewModel(parameters = { parametersOf(movieId) })
    val state by viewModel.state.collectAsStateWithLifecycle(MovieDetailState())
    var seeMore by remember { mutableStateOf(false) }
    var maxOverviewLine by remember { mutableIntStateOf(3) }

    val theme = MaterialTheme.customColorScheme
    val typography = MaterialTheme.appTypography

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        SpotLight(state = state)

        ContainerScreen(
            modifier = Modifier
                .background(MaterialTheme.customColorScheme.surface)
                .fillMaxWidth()
                .weight(1f),
            state = state.uiState
        ) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
            ) {
                Text(
                    text = state.movieDetail.title,
                    style = typography.titleMedium,
                    color = MaterialTheme.customColorScheme.text
                )
                Genre(
                    modifier = Modifier
                        .padding(vertical = 8.dp),
                    data = state.movieDetail.genres
                )
                Detail(
                    modifier = Modifier
                        .padding(vertical = 16.dp),
                    detail = state.movieDetail.details
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    modifier = Modifier.padding(bottom = 4.dp),
                    text = "Overview",
                    style = typography.subtitle1,
                    color = theme.text)
                Text(
                    modifier = Modifier
                        .animateContentSize(),
                    maxLines = maxOverviewLine,
                    overflow = TextOverflow.Ellipsis,
                    onTextLayout = { textLayoutResult ->
                        val isTruncated = textLayoutResult.hasVisualOverflow
                        seeMore = isTruncated
                    },
                    text = state.movieDetail.overview,
                    style = typography.body1,
                    color = MaterialTheme.customColorScheme.secondaryText
                )
                Text(
                    modifier = Modifier
                        .padding(vertical = 4.dp)
                        .clickable {
                            maxOverviewLine = if (seeMore) Int.MAX_VALUE else 3
                        },
                    text = if(seeMore) "Show More" else "Show Less",
                    color = MaterialTheme.customColorScheme.primary20,
                    style = typography.caption
                )
                Spacer(modifier = Modifier.height(21.dp))
                ActorsSection(state.actors)
            }
        }
    }
}

@Composable
private fun ActorsSection(actors: List<ActorEntity>) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(26.dp)
    ) {
        items(
            items = actors,
            key = {item -> "${item.id}-${item.hashCode()}"}
        ) { item ->
            ActorItem(actor = item)
        }
    }
}

@Composable
private fun SpotLight(modifier: Modifier = Modifier, state: MovieDetailState) {
    val theme = MaterialTheme.customColorScheme
    val pagerState = rememberPagerState {
        state.movieImage.backdrops.size.run {
            if (this > 5) 5 else this
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(theme.surface)
            .aspectRatio(1.7f, false)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .align(Alignment.TopCenter)
        ) { index ->
            Image(
                modifier = Modifier
                    .fillMaxSize(),
                url = state.movieImage.backdrops[index].path
            )
        }
        Spacer(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxSize()
                .background(
                    brush =
                        Brush.linearGradient(
                            colors = listOf(Color.Black, Color.Transparent),
                            end = Offset(0f, 500f),
                            start = Offset(0f, Float.POSITIVE_INFINITY)
                        )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DotIndicator(
                count = pagerState.pageCount,
                range = pagerState.currentPage + pagerState.currentPageOffsetFraction
            )
            Spacer(modifier = Modifier.height(10.dp))
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .background(MaterialTheme.customColorScheme.surface)
            )
        }
    }
}