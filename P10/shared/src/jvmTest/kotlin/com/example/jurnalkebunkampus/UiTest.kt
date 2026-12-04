package com.example.jurnalkebunkampus

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.example.jurnalkebunkampus.ai.AsistenGagal
import com.example.jurnalkebunkampus.ui.AsistenScreen
import com.example.jurnalkebunkampus.ui.AsistenViewModel
import com.example.jurnalkebunkampus.ui.FormTanamanScreen
import com.example.jurnalkebunkampus.ui.FormTanamanViewModel
import kotlin.test.Test

// UI test: cari node, lakukan aksi, periksa. ViewModel dioper langsung dengan fake, tanpa Koin.
@OptIn(ExperimentalTestApi::class)
class UiTest {

    @Test
    fun form_tombolSimpanAktifSetelahSemuaDiisi() = runComposeUiTest {
        val vm = FormTanamanViewModel(SumberUji(), dbUji().drafQueries)
        setContent { FormTanamanScreen(onSelesai = {}, onBatal = {}, vm = vm) }

        onNodeWithTag("tombolSimpan").assertIsNotEnabled()

        onNodeWithTag("kolomNama").performTextInput("Cabai Rawit")
        onNodeWithTag("kolomJenis").performTextInput("Sayuran")
        onNodeWithTag("kolomPetak").performTextInput("Petak A3, Kebun Gedung F")
        onNodeWithTag("kolomTanggal").performTextInput("2026-12-04")
        onNodeWithTag("kolomPj").performTextInput("Bela")

        onNodeWithTag("tombolSimpan").assertIsEnabled()
    }

    @Test
    fun asisten_mintaSaran_kartuSaranAiMuncul() = runComposeUiTest {
        val vm = AsistenViewModel(AsistenInstan(), dbUji().drafQueries)
        setContent { AsistenScreen(bukaForm = {}, vm = vm, pakaiGemini = false) }

        onNodeWithTag("kolomDeskripsi").performTextInput("tanam kangkung di pinggir embung")
        onNodeWithTag("tombolMinta").performClick()

        waitUntil(timeoutMillis = 5_000) {
            onAllNodesWithText("Saran AI").fetchSemanticsNodes().isNotEmpty()
        }
        onNodeWithText("Pakai").assertIsEnabled()
        onNodeWithText("Abaikan").assertIsEnabled()
    }

    @Test
    fun asisten_aiGagal_pesanDanCobaLagiMuncul() = runComposeUiTest {
        val vm = AsistenViewModel(AsistenGagal(), dbUji().drafQueries)
        setContent { AsistenScreen(bukaForm = {}, vm = vm, pakaiGemini = false) }

        onNodeWithTag("kolomDeskripsi").performTextInput("tanam kangkung")
        onNodeWithTag("tombolMinta").performClick()

        waitUntil(timeoutMillis = 5_000) {
            onAllNodesWithText("Coba lagi").fetchSemanticsNodes().isNotEmpty()
        }
        // Form tetap bisa dipakai: kolom deskripsi masih aktif
        onNodeWithTag("kolomDeskripsi").assertIsEnabled()
    }
}
