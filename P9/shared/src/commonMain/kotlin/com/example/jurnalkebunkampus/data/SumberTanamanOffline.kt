package com.example.jurnalkebunkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import com.example.jurnalkebunkampus.db.KebunDb
import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.Tanaman
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

// Offline-first: database adalah satu-satunya sumber yang dibaca layar.
class SumberTanamanOffline(
    private val db: KebunDb,
    private val api: TanamanApi
) : SumberOffline<Tanaman> {

    private val q = db.tanamanQueries

    override fun pantauSemua(): Flow<List<Tanaman>> =
        q.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keTanaman() } }

    override fun pantau(id: Int): Flow<Tanaman> =
        q.byId(id.toLong())
            .asFlow()
            .mapToOneOrNull(Dispatchers.Default)
            .filterNotNull()
            .map { it.keTanaman() }

    override suspend fun segarkan() {
        val dariServer = api.semua().map { it.keTanaman() } // kalau gagal, database tidak disentuh
        withContext(Dispatchers.Default) {
            db.transaction {
                q.hapusDariServer()
                dariServer.forEach { simpanLokal(it, kiriman = false) }
            }
        }
    }

    override suspend fun semua(): List<Tanaman> {
        segarkan()
        return withContext(Dispatchers.Default) { q.semua().executeAsList().map { it.keTanaman() } }
    }

    // Detail dibaca dari database dulu, jadi tetap terbuka saat offline.
    override suspend fun ambil(id: Int): Tanaman = withContext(Dispatchers.Default) {
        q.byId(id.toLong()).executeAsOneOrNull()?.keTanaman()
    } ?: api.ambil(id).keTanaman().also {
        withContext(Dispatchers.Default) { simpanLokal(it, kiriman = false) }
    }

    override suspend fun kirim(baru: Tanaman): Tanaman {
        val balasan = api.kirim(baru.keTanamanBaruDto())
        return withContext(Dispatchers.Default) {
            // JSONPlaceholder selalu membalas id yang sama, jadi dijaga supaya tidak bentrok.
            val idTerbesar = q.semua().executeAsList().maxOfOrNull { it.id.toInt() } ?: 0
            val tersimpan = baru.copy(id = maxOf(balasan.id, idTerbesar + 1))
            simpanLokal(tersimpan, kiriman = true)
            tersimpan
        }
    }

    private fun simpanLokal(t: Tanaman, kiriman: Boolean) {
        val status = t.status
        q.simpan(
            t.id.toLong(),
            t.nama,
            t.jenis,
            t.petak,
            t.tanggalTanam,
            t.penanggungJawab,
            when (status) {
                StatusTanaman.Disemai -> "Disemai"
                is StatusTanaman.Tumbuh -> "Tumbuh"
                is StatusTanaman.Dipanen -> "Dipanen"
            },
            t.fotoUrl,
            (status as? StatusTanaman.Tumbuh)?.tinggiCm?.toLong(),
            (status as? StatusTanaman.Dipanen)?.hasilKg,
            if (kiriman) 1L else 0L
        )
    }
}
