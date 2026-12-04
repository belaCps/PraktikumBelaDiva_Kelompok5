package com.example.jurnalkebunkampus

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.jurnalkebunkampus.ai.AsistenTanaman
import com.example.jurnalkebunkampus.ai.SaranTanaman
import com.example.jurnalkebunkampus.data.SumberOffline
import com.example.jurnalkebunkampus.db.KebunDb
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import java.io.IOException

// Database SQLite di memori: kosong setiap test, tidak menyentuh berkas asli
fun dbUji(): KebunDb {
    val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
    KebunDb.Schema.create(driver)
    return KebunDb(driver)
}

fun tanamanUji(id: Int, nama: String = "Kangkung") =
    Tanaman(id, nama, "Sayuran", "Petak B1, Kebun Embung", "2026-11-25", "Divania", null)

// Fake pengganti server: tanpa internet, bisa dibuat gagal, dan mencatat yang dikirim
class SumberUji(awal: List<Tanaman> = emptyList()) : SumberOffline<Tanaman> {
    var gagal = false
    val terkirim = mutableListOf<Tanaman>()
    private val data = MutableStateFlow(awal)

    private fun cekGagal() {
        if (gagal) throw IOException("jaringan mati (uji)")
    }

    override suspend fun semua(): List<Tanaman> { cekGagal(); return data.value }
    override suspend fun ambil(id: Int): Tanaman {
        cekGagal()
        return data.value.firstOrNull { it.id == id } ?: throw NoSuchElementException("id $id")
    }
    override fun pantau(id: Int): Flow<Tanaman> = data.map { list -> list.first { it.id == id } }
    override suspend fun kirim(baru: Tanaman): Tanaman {
        cekGagal()
        val hasil = baru.copy(id = (data.value.maxOfOrNull { it.id } ?: 0) + 1)
        terkirim += hasil
        data.value = data.value + hasil
        return hasil
    }
    override fun pantauSemua(): Flow<List<Tanaman>> = data
    override suspend fun segarkan() { cekGagal() }
}

// Asisten palsu tanpa jeda, supaya UI test tidak menunggu
class AsistenInstan : AsistenTanaman {
    override suspend fun sarankan(deskripsi: String) =
        Result.success(SaranTanaman("Kangkung", "Sayuran", "Kebun Embung", "uji"))
}
