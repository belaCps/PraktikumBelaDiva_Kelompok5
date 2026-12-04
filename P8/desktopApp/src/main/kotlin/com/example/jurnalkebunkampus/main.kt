package com.example.jurnalkebunkampus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.jurnalkebunkampus.data.DriverFactory
import com.example.jurnalkebunkampus.data.Penyedia

fun main() {
    Penyedia.pasang(DriverFactory())
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "JurnalKebunKampus",
        ) {
            App()
        }
    }
}
