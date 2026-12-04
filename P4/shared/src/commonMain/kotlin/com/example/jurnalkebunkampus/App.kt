package com.example.jurnalkebunkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.jurnalkebunkampus.ui.DaftarTanamanViewModel
import com.example.jurnalkebunkampus.ui.FormTanamanScreen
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
        val daftarVm = viewModel { DaftarTanamanViewModel() }
        val daftar by daftarVm.daftar.collectAsState()

        // Pindah layar sederhana dengan satu state. Navigasi sungguhan dibahas minggu depan.
        var tampilForm by rememberSaveable { mutableStateOf(false) }

        if (tampilForm) {
            FormTanamanScreen(
                onSelesai = { tampilForm = false },
                onBatal = { tampilForm = false }
            )
        } else {
            LayarUtama(
                semua = daftar,
                onTambah = { tampilForm = true }
            )
        }
    }
}
