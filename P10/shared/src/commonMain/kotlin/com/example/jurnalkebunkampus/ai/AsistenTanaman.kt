package com.example.jurnalkebunkampus.ai

import kotlinx.coroutines.delay

// ViewModel hanya mengenal interface ini, tidak tahu ada Gemini, Ktor, atau kunci API
interface AsistenTanaman {
    suspend fun sarankan(deskripsi: String): Result<SaranTanaman>
}

// Versi palsu: tanpa kunci dan tanpa kuota. Dipakai saat kunci belum diisi dan untuk unit test.
class AsistenPalsu : AsistenTanaman {
    override suspend fun sarankan(deskripsi: String) = runCatching {
        delay(1000)
        SaranTanaman("Cabai Rawit", "Sayuran", "Kebun Gedung F", "data palsu, kunci API belum diisi")
    }
}

// Selalu gagal, untuk menguji tampilan Gagal tanpa mematikan internet
class AsistenGagal : AsistenTanaman {
    override suspend fun sarankan(deskripsi: String): Result<SaranTanaman> =
        Result.failure(IllegalStateException("gagal sengaja"))
}
