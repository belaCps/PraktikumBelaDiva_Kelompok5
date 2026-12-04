package com.example.jurnalkebunkampus

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.jurnalkebunkampus.nav.RuteAsisten
import com.example.jurnalkebunkampus.nav.RuteBeranda
import com.example.jurnalkebunkampus.nav.RuteDetail
import com.example.jurnalkebunkampus.nav.RuteForm
import com.example.jurnalkebunkampus.nav.RuteProfil
import com.example.jurnalkebunkampus.nav.TAB
import com.example.jurnalkebunkampus.nav.pindahTab
import com.example.jurnalkebunkampus.ui.AsistenScreen
import com.example.jurnalkebunkampus.ui.DaftarTanamanViewModel
import com.example.jurnalkebunkampus.ui.Daun
import com.example.jurnalkebunkampus.ui.DetailTanamanScreen
import com.example.jurnalkebunkampus.ui.DetailTanamanViewModel
import com.example.jurnalkebunkampus.ui.FormTanamanScreen
import com.example.jurnalkebunkampus.ui.Hijau
import com.example.jurnalkebunkampus.ui.HijauMuda
import com.example.jurnalkebunkampus.ui.HijauTua
import com.example.jurnalkebunkampus.ui.Krem
import com.example.jurnalkebunkampus.ui.DaftarTanamanScreen
import com.example.jurnalkebunkampus.ui.DaftarUiState
import com.example.jurnalkebunkampus.ui.ProfilScreen

private val TemaKebun = lightColorScheme(
    primary = Hijau,
    onPrimary = Color.White,
    secondary = HijauMuda,
    background = Krem,
    surface = Color.White
)

@Composable
fun App() {
    MaterialTheme(colorScheme = TemaKebun) {
        val nav = rememberNavController()
        val entry by nav.currentBackStackEntryAsState()
        val tujuan = entry?.destination

        // Menu bawah hanya tampil di tiga layar tab, tidak di detail dan form
        val diLayarTab = TAB.any { tab -> tujuan?.hasRoute(tab.rute::class) == true }

        Scaffold(
            containerColor = Krem,
            bottomBar = {
                if (diLayarTab) {
                    NavigationBar(containerColor = Color.White) {
                        TAB.forEach { tab ->
                            val terpilih = tujuan?.hierarchy?.any { it.hasRoute(tab.rute::class) } == true
                            val warna = if (terpilih) HijauTua else Color.Gray
                            NavigationBarItem(
                                selected = terpilih,
                                onClick = { pindahTab(nav, tab.rute) },
                                icon = { tab.ikon(warna) },
                                label = { Text(tab.label, color = warna) },
                                colors = NavigationBarItemDefaults.colors(indicatorColor = Daun)
                            )
                        }
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(padding).consumeWindowInsets(padding)
            ) {
                // Tab 1: daftar tanaman
                composable<RuteBeranda> {
                    val daftarVm = koinViewModel<DaftarTanamanViewModel>()
                    val state by daftarVm.uiState.collectAsState()
                    // Muat dari server setiap kali Beranda tampil (termasuk setelah kembali dari form)
                    LaunchedEffect(Unit) { daftarVm.muat() }
                    DaftarTanamanScreen(
                        state = state,
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        bukaForm = { nav.navigate(RuteForm) },
                        cobaLagi = daftarVm::muat
                    )
                }

                // Tab 2: asisten AI (minggu 9). Pakai menyalin saran ke draf, lalu form dibuka.
                composable<RuteAsisten> { AsistenScreen(bukaForm = { nav.navigate(RuteForm) }) }

                // Tab 3: profil
                composable<RuteProfil> {
                    val daftarVm = koinViewModel<DaftarTanamanViewModel>()
                    val state by daftarVm.uiState.collectAsState()
                    LaunchedEffect(Unit) { daftarVm.muat() }
                    ProfilScreen((state as? DaftarUiState.Berhasil)?.tanaman)
                }

                // Detail: hanya menerima id, datanya diambil sendiri oleh ViewModel dari server
                composable<RuteDetail> { backStackEntry ->
                    val rute: RuteDetail = backStackEntry.toRoute()
                    val vm = koinViewModel<DetailTanamanViewModel> { parametersOf(rute.id) }
                    val state by vm.uiState.collectAsState()
                    DetailTanamanScreen(
                        state = state,
                        kembali = { nav.popBackStack() },
                        cobaLagi = vm::muat
                    )
                }

                // Form: setelah tersimpan buka detail tanaman baru dan buang Form dari tumpukan
                composable<RuteForm> {
                    FormTanamanScreen(
                        onSelesai = { idBaru ->
                            nav.navigate(RuteDetail(idBaru)) {
                                popUpTo<RuteBeranda>()
                                launchSingleTop = true
                            }
                        },
                        onBatal = { nav.popBackStack() }
                    )
                }
            }
        }
    }
}
