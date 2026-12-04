package com.example.jurnalkebunkampus.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.serialization.SerializationException

// Mengubah exception teknis menjadi pesan yang dimengerti pengguna
fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException ->
        "Server terlalu lama menjawab. Coba lagi."
    is ClientRequestException ->
        if (e.response.status.value == 404) "Data tanaman tidak ditemukan."
        else "Permintaan ditolak server (${e.response.status.value})."
    is ServerResponseException ->
        "Server sedang bermasalah. Coba lagi nanti."
    is SerializationException ->
        "Data dari server tidak sesuai format."
    else ->
        "Tidak bisa terhubung. Periksa internet."
}
