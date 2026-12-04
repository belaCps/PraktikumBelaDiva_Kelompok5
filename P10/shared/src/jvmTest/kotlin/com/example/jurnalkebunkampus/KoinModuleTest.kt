package com.example.jurnalkebunkampus

import com.example.jurnalkebunkampus.ai.AsistenPalsu
import com.example.jurnalkebunkampus.ai.AsistenTanaman
import com.example.jurnalkebunkampus.data.Sumber
import com.example.jurnalkebunkampus.data.SumberOffline
import com.example.jurnalkebunkampus.db.KebunDb
import com.example.jurnalkebunkampus.di.uiModule
import com.example.jurnalkebunkampus.model.Tanaman
import com.example.jurnalkebunkampus.ui.AsistenViewModel
import com.example.jurnalkebunkampus.ui.DaftarTanamanViewModel
import com.example.jurnalkebunkampus.ui.DetailTanamanViewModel
import com.example.jurnalkebunkampus.ui.FormTanamanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertIs

// dataModule asli diganti modul uji: database di memori, SumberUji, dan AsistenPalsu
@OptIn(ExperimentalCoroutinesApi::class)
class KoinModuleTest : KoinTest {
    private val modulUji = module {
        single { dbUji() }
        single { get<KebunDb>().drafQueries }
        single<SumberOffline<Tanaman>> { SumberUji() }
        single<Sumber<Tanaman>> { get<SumberOffline<Tanaman>>() }
        single<AsistenTanaman> { AsistenPalsu() }
    }

    @BeforeTest
    fun siapkan() {
        Dispatchers.setMain(StandardTestDispatcher())
        startKoin { modules(modulUji, uiModule) }
    }

    // Tanpa stopKoin, test berikutnya kena KoinAppAlreadyStartedException
    @AfterTest
    fun bersihkan() {
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun semuaViewModelBisaDirakit() {
        get<DaftarTanamanViewModel>()
        get<FormTanamanViewModel>()
        get<AsistenViewModel>()
        get<DetailTanamanViewModel> { parametersOf(1) }
    }

    @Test
    fun sumberDanAsistenMemakaiVersiUji() {
        assertIs<SumberUji>(get<Sumber<Tanaman>>())
        assertIs<AsistenPalsu>(get<AsistenTanaman>())
    }
}
