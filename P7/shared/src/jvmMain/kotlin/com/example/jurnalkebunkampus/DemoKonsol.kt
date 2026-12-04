package com.example.jurnalkebunkampus

import com.example.jurnalkebunkampus.data.SumberTanamanPalsu
import com.example.jurnalkebunkampus.model.StatusTanaman
import com.example.jurnalkebunkampus.model.label
import com.example.jurnalkebunkampus.model.ringkas
import com.example.jurnalkebunkampus.model.teksFoto
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import kotlin.time.measureTime

fun main() = runBlocking {
    val sumber = SumberTanamanPalsu()

    println("=== 1. Ambil tanaman dan catatan bersamaan (async) ===")
    val waktu = measureTime {
        val tanaman = async { sumber.ambil(1) }
        val catatan = async { sumber.ambilCatatan(1) }

        val t = tanaman.await()
        println("Tanaman : ${t.ringkas()}")
        println("Foto    : ${t.teksFoto()}")
        println("Status  : ${t.status.label()}")
        println("Catatan : ${catatan.await().size} entri jurnal")
    }
    println("Selesai dalam ${waktu.inWholeMilliseconds} ms (sekitar 1000 ms, bukan 1800 ms)")

    println()
    println("=== 2. Pantau perubahan status (Flow) ===")
    println("Sebelum collect")
    sumber.pantau(1)
        .map { it.status }
        .filter { it !is StatusTanaman.Disemai }
        .map { it.label() }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi -> $it") }
    println("Sesudah collect")
}