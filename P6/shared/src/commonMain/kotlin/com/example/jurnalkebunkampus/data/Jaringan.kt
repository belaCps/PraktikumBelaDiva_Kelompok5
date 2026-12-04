package com.example.jurnalkebunkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// Mock API buatan kelompok: file JSON di folder api/ pada repo GitHub kelompok,
// dibaca lewat raw.githubusercontent.com. Tanpa garis miring di akhir.
const val BASE_URL = "https://raw.githubusercontent.com/belaCps/PraktikumBelaDiva_Kelompok5/main/api"

// File statis di GitHub tidak bisa menerima POST, jadi pengiriman memakai
// JSONPlaceholder yang membalas 201 Created dan id baru (data tidak benar-benar disimpan).
const val URL_KIRIM = "https://jsonplaceholder.typicode.com/posts"

// Satu HttpClient untuk seluruh aplikasi.
// HttpClient { } tanpa nama engine memakai engine yang ada di dependency platform:
// OkHttp di Android, CIO di desktop.
fun buatClient() = HttpClient {
    install(ContentNegotiation) {
        val format = Json { ignoreUnknownKeys = true } // kunci tambahan dari server dilewati
        json(format)
        // raw.githubusercontent.com mengirim JSON dengan Content-Type text/plain, jadi didaftarkan juga
        json(format, ContentType.Text.Plain)
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 10_000 // menyerah setelah 10 detik
    }
    expectSuccess = true // kode status bukan 2xx dianggap error
}
