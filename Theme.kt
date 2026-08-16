package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
  primary = BhonduCyan,
  onPrimary = Color(0xFF002028),
  primaryContainer = Color(0xFF004D5C),
  onPrimaryContainer = Color(0xFFB8F5FF),
  secondary = BhonduMagenta,
  onSecondary = Color.White,
  secondaryContainer = Color(0xFF5C0028),
  onSecondaryContainer = Color(0xFFFFD9E4),
  tertiary = BhonduPurple,
  background = DarkBackground,
  onBackground = DarkTextPrimary,
  surface = DarkSurface,
  onSurface = DarkTextPrimary,
  surfaceVariant = DarkSurfaceVariant,
  onSurfaceVariant = DarkTextSecondary,
  outline = DarkCardBorder,
  surfaceTint = BhonduCyan
)

private val LightColorScheme = lightColorScheme(
  primary = BhonduCyanDark,
  onPrimary = Color.White,
  primaryContainer = Color(0xFFC7F3FA),
  onPrimaryContainer = Color(0xFF002028),
  secondary = BhonduMagenta,
  onSecondary = Color.White,
  secondaryContainer = Color(0xFFFFD9E4),
  onSecondaryContainer = Color(0xFF3B0017),
  tertiary = BhonduPurple,
  background = LightBackground,
  onBackground = LightTextPrimary,
  surface = LightSurface,
  onSurface = LightTextPrimary,
  surfaceVariant = LightSurfaceVariant,
  onSurfaceVariant = LightTextSecondary,
  outline = LightCardBorder,
  surfaceTint = BhonduCyanDark
)

@Composable
fun BhonduTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = when {
    dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
      val context = LocalContext.current
      if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    }
    darkTheme -> DarkColorScheme
    else -> LightColorScheme
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}

// Backwards compatibility alias for default template
@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  BhonduTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}
