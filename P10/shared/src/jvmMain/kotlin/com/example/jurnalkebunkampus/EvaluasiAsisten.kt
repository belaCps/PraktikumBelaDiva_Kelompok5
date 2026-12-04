package com.example.jurnalkebunkampus

import com.example.jurnalkebunkampus.ai.AsistenGemini
import com.example.jurnalkebunkampus.ai.buatClientGemini
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import java.io.File
import java.util.Properties

// Sepuluh kasus uji. Kolom benar diisi manusia lebih dulu, sebelum melihat jawaban AI.
private data class Kasus(val deskripsi: String, val jenis: String, val kebun: String)

private val KASUS = listOf(
    Kasus("baru nyemai cabe rawit di petak A3 dekat gedung F", "Sayuran", "Kebun Gedung F"),
    Kasus("tanam kangkung di bedengan pinggir embung", "Sayuran", "Kebun Embung"),
    Kasus("bibit tomat cherry ditaruh di polybag samping gedung F", "Buah", "Kebun Gedung F"),
    Kasus("kemangi ditanam anak asrama di belakang asrama putri", "Rempah", "Kebun Asrama"),
    Kasus("semangka kecil di lahan dekat danau embung", "Buah", "Kebun Embung"),
    Kasus("serai buat bumbu, ditanam di kebun asrama", "Rempah", "Kebun Asrama"),
    Kasus("pakcoy hidroponik di rak dekat embung", "Sayuran", "Kebun Embung"),
    Kasus("jahe merah di pot depan gedung F", "Rempah", "Kebun Gedung F"),
    Kasus("terong ungu ditanam di petak D2 asrama", "Buah", "Kebun Asrama"),
    Kasus("daun bawang di petak C3", "Rempah", "Kebun Embung") // kebun tidak disebut: kasus sulit
)

// Jalankan dari tombol Run di samping fun main (butuh GEMINI_API_KEY di local.properties).
// Hasilnya disalin ke tabel evaluasi di README setiap kali prompt diubah.
fun main() = runBlocking {
    val kunci = System.getenv("GEMINI_API_KEY") ?: bacaKunciLokal()
    require(!kunci.isNullOrBlank()) { "Isi GEMINI_API_KEY di local.properties dulu" }
    val asisten = AsistenGemini(buatClientGemini(), kunci)

    var jenisCocok = 0
    var kebunCocok = 0
    KASUS.forEachIndexed { i, k ->
        val hasil = asisten.sarankan(k.deskripsi).getOrNull()
        val j = hasil?.jenis == k.jenis
        val b = hasil?.kebun == k.kebun
        if (j) jenisCocok++
        if (b) kebunCocok++
        println(
            "| ${i + 1} | ${k.deskripsi} | ${k.jenis} | ${hasil?.jenis ?: "gagal"} | " +
                "${k.kebun} | ${hasil?.kebun ?: "gagal"} | ${if (j && b) "cocok" else "salah"} |"
        )
        delay(4000) // jeda supaya tidak kena batas kuota per menit
    }
    println("Akurasi jenis: ${jenisCocok * 10}% ($jenisCocok dari 10)")
    println("Akurasi kebun: ${kebunCocok * 10}% ($kebunCocok dari 10)")
}

private fun bacaKunciLokal(): String? =
    listOf(File("local.properties"), File("../local.properties"))
        .firstOrNull { it.exists() }
        ?.let { f -> Properties().apply { f.inputStream().use { load(it) } }.getProperty("GEMINI_API_KEY") }
