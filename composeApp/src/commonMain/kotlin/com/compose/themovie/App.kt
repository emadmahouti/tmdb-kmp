package com.compose.themovie

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.compose.themovie.core.presentation.graph.mainGraph
import com.compose.themovie.core.presentation.theme.TheMovieTheme
import com.compose.themovie.core.presentation.theme.customColorScheme
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import themovie.composeapp.generated.resources.Res
import themovie.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    TheMovieTheme {
        Scaffold(modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
        ) { innerPadding ->
            val navController = rememberNavController()
            NavHost(
                modifier = Modifier
                    .background(color = MaterialTheme.customColorScheme.surface),
                navController = navController,
                graph = mainGraph(navController)
            )
        }
    }
}