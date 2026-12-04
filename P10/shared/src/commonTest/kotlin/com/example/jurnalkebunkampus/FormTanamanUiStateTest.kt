package com.example.jurnalkebunkampus

import com.example.jurnalkebunkampus.ui.FormTanamanUiState
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

// Aturan form murni, tanpa ViewModel dan tanpa database
class FormTanamanUiStateTest {
    private val lengkap = FormTanamanUiState(
        nama = "Cabai Rawit",
        jenis = "Sayuran",
        petak = "Petak A3, Kebun Gedung F",
        tanggalTanam = "2026-12-04",
        penanggungJawab = "Bela"
    )

    @Test
    fun semuaTerisi_bisaSimpan() {
        // Arrange sudah di atas, Act + Assert:
        assertTrue(lengkap.bisaSimpan)
    }

    @Test
    fun namaHanyaSpasi_tidakBisaSimpan() {
        val state = lengkap.copy(nama = "   ")
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun tanggalSalahFormat_tidakValid() {
        val state = lengkap.copy(tanggalTanam = "4-12-2026")
        assertFalse(state.tanggalValid)
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun sedangMenyimpan_tidakBisaSimpanLagi() {
        val state = lengkap.copy(sedangMenyimpan = true)
        assertFalse(state.bisaSimpan)
    }
}
