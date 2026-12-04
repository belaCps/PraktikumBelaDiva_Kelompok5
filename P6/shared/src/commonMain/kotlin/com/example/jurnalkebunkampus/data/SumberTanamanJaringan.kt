package com.example.jurnalkebunkampus.data

import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Implementasi Sumber yang isinya dari server lewat Ktor.
// Catatan: server POST (JSONPlaceholder) hanya memalsukan penyimpanan,
// jadi tanaman yang berhasil dikirim juga disimpan di memori supaya tetap tampil di daftar dan detail.
class SumberTanamanJaringan(
    private val api: TanamanApi
) : Sumber<Tanaman> {

    private val terkirim = mutableListOf<Tanaman>()

    override suspend fun semua(): List<Tanaman> {
        val dariServer = api.semua().map { it.keTanaman() }
        val idServer = dariServer.map { it.id }.toSet()
        return dariServer + terkirim.filter { it.id !in idServer }
    }

    override suspend fun ambil(id: Int): Tanaman =
        terkirim.find { it.id == id } ?: api.ambil(id).keTanaman()

    override fun pantau(id: Int): Flow<Tanaman> = flow { emit(ambil(id)) }

    override suspend fun kirim(baru: Tanaman): Tanaman {
        val balasan = api.kirim(baru.keTanamanBaruDto())
        // Pakai id dari server, isi lain dari yang kita kirim.
        // JSONPlaceholder selalu membalas id yang sama, jadi dijaga supaya tidak bentrok.
        val idBaru = maxOf(balasan.id, (terkirim.maxOfOrNull { it.id } ?: 0) + 1)
        val tersimpan = baru.copy(id = idBaru)
        terkirim.removeAll { it.id == tersimpan.id }
        terkirim += tersimpan
        return tersimpan
    }
}
