package com.example.jurnalkebunkampus.data

import kotlinx.coroutines.flow.Flow

// Kontrak sumber data. Layar dan ViewModel hanya kenal interface ini,
// jadi sumber palsu bisa diganti sumber jaringan tanpa mengubah layar.
interface Sumber<T> {
    suspend fun semua(): List<T>        // baru di P6
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(baru: T): T       // baru di P6
}
