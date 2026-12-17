package com.example.pz5_filatov_pr_24103.ui.theme

import android.app.Activity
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
    primary = Color(0xFF2E6B6E),
    onPrimary = Color.White,
    secondary = Color(0xFF424242),
    onSecondary = Color.White,
    background = Color(0xFF121212),
    onBackground = Color.White,
    surface = Color(0xFF2A2A2A),
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF4A9B9F),
    onPrimary = Color.Black,
    secondary = Color(0xFFD9D9D9),
    onSecondary = Color.Black,
    background = Color(0xFF4A9B9F),
    onBackground = Color.Black,
    surface = Color(0xFFD9D9D9),
    onSurface = Color.Black
)

@Composable
fun Pz5_Filatov_PR24103Theme( // ← ИМЯ ТЕМЫ ИСПРАВЛЕНО ПОД ТВОЙ ПРОЕКТ
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // ← ПОСТАВИЛ FALSE, ЧТОБЫ ТВОЙ ЦВЕТ НЕ СБИВАЛСЯ
    content: @Composable () -> Unit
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