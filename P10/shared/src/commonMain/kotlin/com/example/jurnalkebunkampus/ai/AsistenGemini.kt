package com.example.jurnalkebunkampus.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// Cocokkan nama model dengan dokumentasi Gemini, API ini sering diperbarui
const val GEMINI_MODEL = "gemini-2.5-flash"
const val URL_GEMINI =
    "https://generativelanguage.googleapis.com/v1beta/models/$GEMINI_MODEL:generateContent"

private val formatJson = Json {
    ignoreUnknownKeys = true
    explicitNulls = false // field skema yang null tidak ikut dikirim
}

// Client khusus Gemini: jawaban AI bisa lebih lama dari server data biasa
fun buatClientGemini() = HttpClient {
    install(ContentNegotiation) { json(formatJson) }
    install(HttpTimeout) { requestTimeoutMillis = 30_000 }
    expectSuccess = true
}

// Kunci dikirim lewat konstruktor, tidak pernah ditulis di kode
class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String
) : AsistenTanaman {
    override suspend fun sarankan(deskripsi: String) = runCatching {
        val jawab: GeminiResponse = client.post(URL_GEMINI) {
            header("x-goog-api-key", kunci)
            contentType(ContentType.Application.Json)
            setBody(permintaan(susunPrompt(deskripsi)))
        }.body()
        // JSON saran ada di dalam teks: candidates -> content -> parts -> text
        val teks = jawab.candidates?.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")
        formatJson.decodeFromString<SaranTanaman>(teks)
    }
}
