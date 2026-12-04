package com.example.jurnalkebunkampus.ai

import kotlinx.serialization.Serializable

// Bentuk responseSchema Gemini, ditulis sekali di Kotlin
@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val enum: List<String>? = null,
    val required: List<String>? = null
)

val SKEMA_SARAN = Skema(
    "OBJECT",
    properties = mapOf(
        "nama" to Skema("STRING"),
        "jenis" to Skema("STRING", enum = JENIS),
        "kebun" to Skema("STRING", enum = KEBUN),
        "alasan" to Skema("STRING")
    ),
    required = listOf("nama", "jenis", "kebun")
)
