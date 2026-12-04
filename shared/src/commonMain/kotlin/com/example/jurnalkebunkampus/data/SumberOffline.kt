package com.example.jurnalkebunkampus.data

import kotlinx.coroutines.flow.Flow

// Sumber yang bisa dipakai offline: layar mengamati data lokal, jaringan hanya menyegarkan.
interface SumberOffline<T> : Sumber<T> {
    fun pantauSemua(): Flow<List<T>>
    suspend fun segarkan()
}
