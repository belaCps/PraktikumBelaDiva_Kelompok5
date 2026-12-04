package com.example.jurnalkebunkampus

import com.example.jurnalkebunkampus.ai.AsistenGagal
import com.example.jurnalkebunkampus.ai.AsistenPalsu
import com.example.jurnalkebunkampus.ai.SaranTanaman
import com.example.jurnalkebunkampus.platform.HasilFoto
import com.example.jurnalkebunkampus.ui.AsistenUiState
import com.example.jurnalkebunkampus.ui.AsistenViewModel
import com.example.jurnalkebunkampus.ui.DaftarTanamanViewModel
import com.example.jurnalkebunkampus.ui.DaftarUiState
import com.example.jurnalkebunkampus.ui.DetailTanamanViewModel
import com.example.jurnalkebunkampus.ui.DetailUiState
import com.example.jurnalkebunkampus.ui.FormTanamanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

// ViewModel diuji dengan fake: tanpa internet, tanpa kunci API, tanpa emulator
@OptIn(ExperimentalCoroutinesApi::class)
class ViewModelTest {
    @BeforeTest fun siapkan() = Dispatchers.setMain(StandardTestDispatcher())
    @AfterTest fun bersihkan() = Dispatchers.resetMain()

    private fun FormTanamanViewModel.isiLengkap() {
        ubahNama("Cabai Rawit")
        ubahJenis("Sayuran")
        ubahPetak("Petak A3, Kebun Gedung F")
        ubahTanggal("2026-12-04")
        ubahPenanggungJawab("Bela")
    }

    // ---------- Form ----------
    @Test
    fun form_simpanBerhasil_idTerisiDanTerkirim() = runTest {
        val sumber = SumberUji()
        val db = dbUji()
        val vm = FormTanamanViewModel(sumber, db.drafQueries)
        vm.isiLengkap()

        vm.simpan()
        advanceUntilIdle()

        assertEquals(1, sumber.terkirim.size)
        assertNotNull(vm.uiState.value.idTersimpan)
        assertNull(db.drafQueries.ambilDraf().executeAsOneOrNull())
    }

    @Test
    fun form_simpanGagal_pesanMunculIsianTetap() = runTest {
        val sumber = SumberUji().apply { gagal = true }
        val vm = FormTanamanViewModel(sumber, dbUji().drafQueries)
        vm.isiLengkap()

        vm.simpan()
        advanceUntilIdle()

        assertTrue(sumber.terkirim.isEmpty())
        assertNotNull(vm.uiState.value.pesanError)
        assertEquals("Cabai Rawit", vm.uiState.value.nama)
    }

    @Test
    fun form_izinKameraDitolakPermanen_tombolPengaturanMuncul() = runTest {
        val vm = FormTanamanViewModel(SumberUji(), dbUji().drafQueries)

        vm.terimaFoto(HasilFoto.Ditolak(permanen = true))

        assertTrue(vm.uiState.value.izinDitolakPermanen)
        assertNotNull(vm.uiState.value.pesanFoto)
    }

    // ---------- Asisten ----------
    @Test
    fun asisten_awalKosong() {
        val vm = AsistenViewModel(AsistenPalsu(), dbUji().drafQueries)
        assertIs<AsistenUiState.Kosong>(vm.ui.value)
    }

    @Test
    fun asisten_mintaBerhasil_keadaanSaran() = runTest {
        val vm = AsistenViewModel(AsistenPalsu(), dbUji().drafQueries)
        vm.minta("tanam cabai di gedung F")
        advanceUntilIdle()
        assertIs<AsistenUiState.Saran>(vm.ui.value)
    }

    @Test
    fun asisten_mintaGagal_keadaanGagalTanpaCrash() = runTest {
        val vm = AsistenViewModel(AsistenGagal(), dbUji().drafQueries)
        vm.minta("tanam cabai di gedung F")
        advanceUntilIdle()
        assertIs<AsistenUiState.Gagal>(vm.ui.value)
    }

    @Test
    fun asisten_pakai_saranMasukDrafBukanTanaman() {
        val db = dbUji()
        val vm = AsistenViewModel(AsistenPalsu(), db.drafQueries)

        vm.pakai(SaranTanaman("Kangkung", "Sayuran", "Kebun Embung"))

        val draf = db.drafQueries.ambilDraf().executeAsOne()
        assertEquals("Kangkung", draf.nama)
        assertEquals("Kebun Embung", draf.petak)
        assertIs<AsistenUiState.Kosong>(vm.ui.value)
    }

    // ---------- Daftar dan detail ----------
    @Test
    fun detail_idTidakAda_keadaanGagal() = runTest {
        val vm = DetailTanamanViewModel(99, SumberUji(listOf(tanamanUji(1))))
        advanceUntilIdle()
        assertIs<DetailUiState.Gagal>(vm.uiState.value)
    }

    @Test
    fun daftar_kosongDanServerMati_keadaanGagal() = runTest {
        val vm = DaftarTanamanViewModel(SumberUji().apply { gagal = true })
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { vm.uiState.collect {} }

        vm.muat()
        advanceUntilIdle()

        assertIs<DaftarUiState.Gagal>(vm.uiState.value)
    }

    @Test
    fun daftar_adaDataLokalDanServerMati_tetapTampil() = runTest {
        val vm = DaftarTanamanViewModel(SumberUji(listOf(tanamanUji(1))).apply { gagal = true })
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { vm.uiState.collect {} }

        vm.muat()
        advanceUntilIdle()

        val state = assertIs<DaftarUiState.Berhasil>(vm.uiState.value)
        assertEquals(1, state.tanaman.size)
        assertNotNull(state.pesan) // pita "Menampilkan data terakhir"
    }
}
