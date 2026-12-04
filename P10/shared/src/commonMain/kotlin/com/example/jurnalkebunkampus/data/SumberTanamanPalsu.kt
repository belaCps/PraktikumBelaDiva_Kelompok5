package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.model.CatatanJurnal
import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberTanamanPalsu : Sumber<Tanaman> {

    // Data contoh di memori (dipakai sebelum ada server, dan untuk DemoKonsol)
    private val daftarTanaman = dataContohTanaman.toMutableList()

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

    override suspend fun semua(): List<Tanaman> {
        delay(800)
        return daftarTanaman.toList()
    }

    override suspend fun kirim(baru: Tanaman): Tanaman {
        delay(800)
        val tersimpan = baru.copy(id = (daftarTanaman.maxOfOrNull { it.id } ?: 0) + 1)
        daftarTanaman += tersimpan
        return tersimpan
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