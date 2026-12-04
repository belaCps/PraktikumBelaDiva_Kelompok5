package com.example.jurnalkebunkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jurnalkebunkampus.ai.AsistenTanaman
import com.example.jurnalkebunkampus.ai.SaranTanaman
import com.example.jurnalkebunkampus.data.Penyedia
import com.example.jurnalkebunkampus.db.DrafQueries
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AsistenViewModel(
    private val asisten: AsistenTanaman = Penyedia.asisten,
    private val draf: DrafQueries = Penyedia.db.drafQueries
) : ViewModel() {
    private val _ui = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val ui: StateFlow<AsistenUiState> = _ui.asStateFlow()

    fun minta(deskripsi: String) {
        if (deskripsi.isBlank() || _ui.value == AsistenUiState.Memuat) return
        viewModelScope.launch {
            _ui.value = AsistenUiState.Memuat
            _ui.value = asisten.sarankan(deskripsi).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = { e ->
                    // Detail untuk developer ke log, pengguna cukup pesan pendek
                    println("[Asisten] gagal: $e")
                    AsistenUiState.Gagal(pesanAi(e))
                }
            )
        }
    }

    // Saran tidak langsung disimpan sebagai tanaman. Isinya disalin ke draf form,
    // lalu pengguna sendiri yang memeriksa dan menekan Simpan.
    fun pakai(saran: SaranTanaman) {
        val lama = draf.ambilDraf().executeAsOneOrNull()
        draf.simpanDraf(
            saran.nama.trim(),
            saran.jenis.trim(),
            saran.kebun.trim(),
            lama?.tanggalTanam ?: "",
            lama?.penanggungJawab ?: ""
        )
        _ui.value = AsistenUiState.Kosong
    }

    fun abaikan() {
        _ui.value = AsistenUiState.Kosong
    }
}

// Pesan singkat untuk pengguna sesuai penyebab gagal
private fun pesanAi(e: Throwable): String = when {
    e is HttpRequestTimeoutException -> "AI terlalu lama menjawab. Coba lagi."
    e is ClientRequestException && e.response.status.value == 429 ->
        "Kuota AI sedang habis. Coba lagi nanti."
    else -> "Saran AI belum bisa dibuat. Form tetap bisa diisi manual."
}
