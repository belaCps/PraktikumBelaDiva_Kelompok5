package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update

// Sumber palsu yang menyimpan daftar tanaman dalam MutableStateFlow.
// Satu objek dipakai bersama oleh layar daftar, detail, dan form.
// Mengimplementasikan Sumber<Tanaman?> dari minggu 2: null berarti id tidak ditemukan.
object SumberDaftarTanaman : Sumber<Tanaman?> {
    private val _daftar = MutableStateFlow(dataContohTanaman)
    val daftar: StateFlow<List<Tanaman>> = _daftar.asStateFlow()

    fun tambah(tanaman: Tanaman) {
        _daftar.update { it + tanaman }
    }

    fun idBerikutnya(): Int = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1

    override suspend fun ambil(id: Int): Tanaman? {
        delay(500) // pura-pura menunggu server
        return _daftar.value.find { it.id == id }
    }

    // Detail memantau satu tanaman berdasarkan id, jadi selalu dapat versi terbaru
    override fun pantau(id: Int): Flow<Tanaman?> =
        _daftar
            .map { daftar -> daftar.find { it.id == id } }
            .distinctUntilChanged()
            .onStart { delay(500) } // supaya keadaan Memuat sempat terlihat
}
