package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Sumber palsu yang menyimpan daftar tanaman dalam MutableStateFlow.
// Satu objek dipakai bersama oleh layar daftar dan form, jadi data baru langsung muncul di daftar.
object SumberDaftarTanaman {
    private val _daftar = MutableStateFlow(dataContohTanaman)
    val daftar: StateFlow<List<Tanaman>> = _daftar.asStateFlow()

    fun tambah(tanaman: Tanaman) {
        _daftar.update { it + tanaman }
    }

    fun idBerikutnya(): Int = (_daftar.value.maxOfOrNull { it.id } ?: 0) + 1
}
