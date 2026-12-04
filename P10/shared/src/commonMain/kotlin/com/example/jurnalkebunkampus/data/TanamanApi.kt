package com.example.jurnalkebunkampus.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

// Semua panggilan ke server ada di sini. body() membaca JSON menjadi tipe yang diminta fungsi.
class TanamanApi(private val client: HttpClient) {

    // GET /tanaman.json: ambil semua tanaman
    suspend fun semua(): List<TanamanDto> =
        client.get("$BASE_URL/tanaman.json").body()

    // GET /tanaman/{id}.json: ambil satu tanaman (id yang tidak ada dijawab 404)
    suspend fun ambil(id: Int): TanamanDto =
        client.get("$BASE_URL/tanaman/$id.json").body()

    // POST: kirim tanaman baru, server membalas 201 Created dengan id baru
    suspend fun kirim(baru: TanamanBaruDto): TanamanDto =
        client.post(URL_KIRIM) {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()
}
