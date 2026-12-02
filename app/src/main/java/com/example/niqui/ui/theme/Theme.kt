
package com.example.niqui.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val NiquiLightColorScheme = lightColorScheme(
    primary = Aqua,
    onPrimary = TextPrimary,

    secondary = DarkGreen,
    onSecondary = SurfaceWhite,

    tertiary = LightAqua,
    onTertiary = TextPrimary,

    background = Background,
    onBackground = TextPrimary,

    surface = SurfaceWhite,
    onSurface = TextPrimary,

    surfaceVariant = LightAqua,
    onSurfaceVariant = TextPrimary,

    error = ErrorColor,
    onError = SurfaceWhite
)

private val NiquiDarkColorScheme = darkColorScheme(
    primary = Aqua,
    onPrimary = TextPrimary,

    secondary = DarkGreen,
    onSecondary = SurfaceWhite,

    tertiary = LightAqua,
    onTertiary = TextPrimary,

    background = Background,
    onBackground = TextPrimary,

    surface = SurfaceWhite,
    onSurface = TextPrimary,

    surfaceVariant = LightAqua,
    onSurfaceVariant = TextPrimary,

    error = ErrorColor,
    onError = SurfaceWhite
)

@Composable
fun NiquiTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        NiquiDarkColorScheme
    } else {
        NiquiLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
