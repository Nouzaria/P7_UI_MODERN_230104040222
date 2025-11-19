package id.antasari.p7_ui_modern_230104040222.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = Primary40,
    onPrimary = Neutral99,
    primaryContainer = Primary80,
    onPrimaryContainer = Neutral10,
    secondary = Secondary40,
    onSecondary = Neutral99,
    tertiary = Tertiary40,
    onTertiary = Neutral99,
    error = Error40,
    onError = Neutral99,
    background = Neutral99,
    onBackground = Neutral10,
    surface = Neutral99,
    onSurface = Neutral10
)

private val DarkColorScheme = darkColorScheme(
    primary = Primary80,
    onPrimary = Neutral10,
    primaryContainer = Primary40,
    onPrimaryContainer = Neutral99,
    secondary = Secondary80,
    onSecondary = Neutral10,
    tertiary = Tertiary80,
    onTertiary = Neutral10,
    error = Error80,
    onError = Neutral10,
    background = Neutral10,
    onBackground = Neutral99,
    surface = Neutral20,
    onSurface = Neutral99
)

/**
 * Dynamic color (opsional) → aktif kalau `dynamicColor = true` dan Android 12+.
 */
@Composable
fun MyAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,   // << bagian Dynamic Color
    content: @Composable () -> Unit
) {
    val context = LocalContext.current

    val colorScheme =
        if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        } else {
            if (darkTheme) DarkColorScheme else LightColorScheme
        }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
