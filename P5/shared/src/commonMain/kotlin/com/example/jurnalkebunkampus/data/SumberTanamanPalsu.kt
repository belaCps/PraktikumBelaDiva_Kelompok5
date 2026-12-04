package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.model.CatatanJurnal
import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberTanamanPalsu : Sumber<Tanaman> {

    private val daftarTanaman = listOf(
        Tanaman(1, "Cabai Rawit", "Sayuran", "Petak A3, Kebun Gedung F",
            "2026-11-20", "Bela", null),
        Tanaman(2, "Kangkung", "Sayuran", "Petak B1, Kebun Embung",
            "2026-11-25", "Divania", "https://contoh.itera.ac.id/foto/kangkung.jpg")
    )

    private val daftarCatatan = listOf(
        CatatanJurnal(1, 1, "2026-11-21", "Penyiraman", "Disiram 1 liter pagi hari", "Bela", null),
        CatatanJurnal(2, 1, "2026-11-28", "Pengukuran", "Tunas pertama muncul", "Bela", null)
    )

    private fun cari(id: Int): Tanaman =
        daftarTanaman.find { it.id == id }
            ?: throw NoSuchElementException("Tanaman #$id tidak ditemukan")

    override suspend fun ambil(id: Int): Tanaman {
        delay(1000) // pura-pura menunggu server
        return cari(id)
    }

    suspend fun ambilCatatan(tanamanId: Int): List<CatatanJurnal> {
        delay(800)
        return daftarCatatan.filter { it.tanamanId == tanamanId }
    }

    override fun pantau(id: Int): Flow<Tanaman> = flow {
        val awal = cari(id)
        emit(awal)
        delay(1500)
        emit(awal.copy(status = StatusTanaman.Tumbuh(12)))
        delay(1500)
        emit(awal.copy(status = StatusTanaman.Tumbuh(35)))
        delay(2000)
        emit(awal.copy(status = StatusTanaman.Dipanen(1.5)))
    }
}