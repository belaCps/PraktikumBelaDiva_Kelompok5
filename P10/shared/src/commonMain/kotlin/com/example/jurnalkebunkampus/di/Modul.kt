package com.example.jurnalkebunkampus.di

import com.example.jurnalkebunkampus.ai.AsistenTanaman
import com.example.jurnalkebunkampus.data.Penyedia
import com.example.jurnalkebunkampus.data.Sumber
import com.example.jurnalkebunkampus.data.SumberOffline
import com.example.jurnalkebunkampus.db.KebunDb
import com.example.jurnalkebunkampus.model.Tanaman
import com.example.jurnalkebunkampus.ui.AsistenViewModel
import com.example.jurnalkebunkampus.ui.DaftarTanamanViewModel
import com.example.jurnalkebunkampus.ui.DetailTanamanViewModel
import com.example.jurnalkebunkampus.ui.FormTanamanViewModel
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

// Lapisan data: dibuat sekali (single) dan dipakai bersama.
// Penyedia tetap yang membuat database dan memilih Gemini atau AsistenPalsu dari kunci.
val dataModule = module {
    single<KebunDb> { Penyedia.db }
    single { get<KebunDb>().drafQueries }
    single<SumberOffline<Tanaman>> { Penyedia.tanaman }
    single<Sumber<Tanaman>> { get<SumberOffline<Tanaman>>() }
    single<AsistenTanaman> { Penyedia.asisten }
}

// Lapisan UI: setiap layar mendapat ViewModel lewat koinViewModel()
val uiModule = module {
    viewModel { DaftarTanamanViewModel(get()) }
    viewModel { (id: Int) -> DetailTanamanViewModel(id, get()) }
    viewModel { FormTanamanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get(), get()) }
}

// Dipanggil tiap platform setelah Penyedia.pasang(). Aman dipanggil ulang
// (misalnya Activity dibuat ulang saat layar diputar).
fun mulaiKoin() {
    if (GlobalContext.getOrNull() == null) {
        startKoin { modules(dataModule, uiModule) }
    }
}
