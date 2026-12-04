package com.example.jurnalkebunkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.jurnalkebunkampus.ui.Hijau
import com.example.jurnalkebunkampus.ui.HijauMuda
import com.example.jurnalkebunkampus.ui.Krem
import com.example.jurnalkebunkampus.ui.LayarUtama

private val TemaKebun = lightColorScheme(
    primary = Hijau,
    onPrimary = Color.White,
    secondary = HijauMuda,
    background = Krem,
    surface = Color.White
)

@Composable
fun App() {
    MaterialTheme(colorScheme = TemaKebun) {
        LayarUtama()
    }
}
