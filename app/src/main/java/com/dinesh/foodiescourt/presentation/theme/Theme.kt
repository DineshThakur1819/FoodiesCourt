package com.dinesh.foodiescourt.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(

    primary = OrangePrimary,
    secondary = OrangeLight,
    background = CreamBackground,
    surface = White,
    onPrimary = White,
    onBackground = DarkText
)

private val DarkColors = darkColorScheme(

    primary = OrangePrimary,
    secondary = OrangeLight,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = White
)

@Composable
fun FoodiesCourtTheme(

    darkTheme: Boolean = isSystemInDarkTheme(),

    content: @Composable () -> Unit
) {

    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(

        colorScheme = colors,
        typography = Typography(),
        content = content
    )
}