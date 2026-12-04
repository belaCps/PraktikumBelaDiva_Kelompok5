package com.example.jurnalkebunkampus.nav

import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination

// Pindah tab tanpa menumpuk back stack:
// - popUpTo start destination: buang layar di atas Beranda, simpan isinya (saveState)
// - launchSingleTop: jangan dobel kalau tab yang sama ditekan lagi
// - restoreState: pulihkan isi tab saat kembali dibuka
fun pindahTab(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
