package com.compose.themovie.home.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.compose.themovie.core.presentation.theme.appTypography
import com.compose.themovie.core.presentation.theme.customColorScheme
import com.compose.themovie.core.presentation.ui.screenState.DotLoading
import com.compose.themovie.core.presentation.ui.Image
import com.compose.themovie.core.presentation.ui.TopBar
import com.compose.themovie.core.presentation.ui.screenState.ContainerScreen
import com.compose.themovie.core.presentation.ui.screenState.state
import com.compose.themovie.core.util.imageBaseUrl
import com.compose.themovie.home.domain.model.HomeEntity
import com.compose.themovie.home.presentation.HomeViewModel
import com.compose.themovie.home.presentation.util.HomeCallbacks
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(callback: HomeCallbacks) {

    val typography = MaterialTheme.appTypography
    val color = MaterialTheme.customColorScheme

    val viewModel = koinViewModel<HomeViewModel>()
    val listState = rememberLazyGridState()
    val pagerState = rememberPagerState { 5 }
    val state by viewModel.state.collectAsStateWithLifecycle()

    val isAtEnd by remember {
        derivedStateOf {
            val lastItem = listState.layoutInfo.visibleItemsInfo.lastOrNull()
            val totalItem = state.discovery.size
            lastItem != null && lastItem.index >= totalItem - 6
        }
    }

    LaunchedEffect(isAtEnd) {
        if (isAtEnd) {
            viewModel.paginator.load()
        }
    }

    Column(
        modifier = Modifier
    ) {
        TopBar(modifier = Modifier.statusBarsPadding()) {
            Text(
                text = "Discovery"
            )
        }
        ContainerScreen(
            modifier = Modifier
                .padding(top = 8.dp)
                .fillMaxWidth()
                .weight(1f),
            state = state.uiState
        ) {
            LazyVerticalGrid(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding(),
                contentPadding = PaddingValues(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                columns = GridCells.Fixed(2)
            ) {
                item(span = { GridItemSpan(2) }) {
                    HorizontalPager(
                        state = pagerState,
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) { index ->
                        if (state.popular.isNotEmpty()) {
                            val item = remember { state.popular[index] }
                            SpotlightItem(
                                modifier = Modifier.clickable {
                                    callback.movieItemClicked(item.id)
                                },
                                data = item
                            )
                        }
                    }
                }

                item(span = { GridItemSpan(2) }) {
                    if (state.discovery.isNotEmpty())
                        Column {
                            Text(
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 18.dp, horizontal = 12.dp),
                                text = "Discovery",
                                style = typography.headlineMedium.copy(color = color.text),)
                        }
                }

                items(state.discovery.size, key = {index -> "${state.discovery[index]}-$index"}) { index ->
                    val item = remember { state.discovery[index] }
                    HomeItem(
                        modifier = Modifier
                            .clickable {
                                callback.movieItemClicked(item.id)
                            }
                            .padding(horizontal = 6.dp),
                        data = item,
                        index = index
                    )
                }

                state(state = state.listState)
            }
        }
    }
}

@Composable
fun SpotlightItem(modifier: Modifier, data: HomeEntity) {
    Box(
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .aspectRatio(1.6f, false)
            .clip(RoundedCornerShape(8.dp))
    ) {
        Image(
            modifier = modifier
                .fillMaxSize()
                .background(color = Color.LightGray),
            url = imageBaseUrl + data.backdropPath
        )
    }
}

@Composable
fun HomeItem(modifier: Modifier, data: HomeEntity, index: Int) {
    val typography = MaterialTheme.appTypography

    Column(
        modifier = modifier.let {
            if (index % 2 == 0)
                it.then(Modifier.padding(start = 20.dp))
            else
                it.then(Modifier.padding(end = 20.dp))
        }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(.8f, false)
                .clip(RoundedCornerShape(8.dp)),
        ) {
            Image(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color.LightGray),
                url = imageBaseUrl + data.poster
            )
            Text(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .clip(RoundedCornerShape(bottomEnd = 8.dp, topStart = 8.dp))
                    .background(color = Color.White)
                    .padding(4.dp),
                text = data.voteAverage,
                style = typography.body1.copy(color=MaterialTheme.customColorScheme.primary)
            )
        }
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            text = data.originalTitle,
            style = typography.titleSmall.copy(color=MaterialTheme.customColorScheme.text)
        )
    }
}