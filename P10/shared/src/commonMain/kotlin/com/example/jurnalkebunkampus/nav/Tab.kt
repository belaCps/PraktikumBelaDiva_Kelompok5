package com.example.jurnalkebunkampus.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.jurnalkebunkampus.ui.IkonAsisten
import com.example.jurnalkebunkampus.ui.IkonProfil
import com.example.jurnalkebunkampus.ui.IkonRumah

// Data tiga tab di menu bawah
class Tab(
    val label: String,
    val rute: Any,
    val ikon: @Composable (Color) -> Unit
)

val TAB = listOf(
    Tab("Beranda", RuteBeranda) { IkonRumah(it) },
    Tab("Asisten", RuteAsisten) { IkonAsisten(it) },
    Tab("Profil", RuteProfil) { IkonProfil(it) }
)
