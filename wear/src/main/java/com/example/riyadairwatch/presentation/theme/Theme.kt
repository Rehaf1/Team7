package com.example.riyadairwatch.presentation.theme

import androidx.compose.runtime.Composable
import androidx.wear.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush

val RiyadhAirPurple = Color(0xFF230C56)
val RiyadhAirPurpleLight = Color(0xFF6A4FB5)

val RiyadhAirGradient = Brush.verticalGradient(
    colors = listOf(
        RiyadhAirPurpleLight,
        RiyadhAirPurple
    )
)

@Composable
fun RiyadAirWatchTheme(
    content: @Composable () -> Unit
) {
    /**
     * Empty theme to customize for your app.
     * See: https://developer.android.com/jetpack/compose/designsystems/custom
     */
    MaterialTheme(
        content = content

    )
}