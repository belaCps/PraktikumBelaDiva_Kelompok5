package com.example.jurnalkebunkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.jurnalkebunkampus.data.DriverFactory
import com.example.jurnalkebunkampus.data.Penyedia
import com.example.jurnalkebunkampus.di.mulaiKoin

fun main() {
    // Kunci Gemini dari variabel lingkungan (diisi Gradle dari local.properties)
    Penyedia.pasang(DriverFactory(), System.getenv("GEMINI_API_KEY") ?: "")
    mulaiKoin() // P10: dependency disediakan Koin
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "JurnalKebunKampus",
        ) {
            App()
        }
    }
}
