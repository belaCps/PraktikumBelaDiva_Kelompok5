# P5 - Navigasi Antar Layar

Lima layar JurnalKebunKampus tersambung lewat NavHost dengan rute bertipe (`@Serializable`), plus menu bawah tiga tab.

## Checkpoint minggu 5

| No | Syarat | Wujudnya |
|---|---|---|
| 1 | Lima layar tersambung: NavHost dengan lima rute bertipe | `nav/Rute.kt` (RuteBeranda, RuteAsisten, RuteProfil, RuteDetail(id), RuteForm), `App.kt` |
| 2 | Detail dengan id: kartu di daftar membuka detail yang memuat datanya sendiri | `LayarUtama` mengirim `bukaDetail(id)`, `ui/DetailTanamanViewModel.kt` memantau `SumberDaftarTanaman.pantau(id)` dengan `stateIn` |
| 3 | Menu bawah rapi: tiga tab dengan popUpTo, saveState, restoreState | `nav/PindahTab.kt`, `nav/Tab.kt`, `NavigationBar` di `App.kt` |

## Peta navigasi

```mermaid
flowchart TD
    subgraph TAB["NavigationBar, tiga tab"]
        B["RuteBeranda<br/>Daftar tanaman"]
        A["RuteAsisten<br/>Fitur AI, minggu 9"]
        P["RuteProfil<br/>Profil kelompok dan ringkasan kebun"]
    end
    B -- "ketuk kartu" --> D["RuteDetail(id)<br/>Detail satu tanaman"]
    B -- "tombol +" --> F["RuteForm<br/>Tambah tanaman"]
    F -- "simpan: buka detail baru,<br/>Form dibuang dari tumpukan" --> D
```

- Pindah tab memakai `pindahTab()`: `popUpTo(startDestination) { saveState = true }`, `launchSingleTop = true`, `restoreState = true`, jadi tumpukan tidak menumpuk.
- Detail dan Form punya tombol kembali (`popBackStack()`), menu bawah disembunyikan di dua layar ini.
- Setelah tanaman baru disimpan, aplikasi membuka detailnya dengan `popUpTo<RuteBeranda>()`, jadi tombol kembali langsung ke daftar, bukan ke form.
- Layar tidak kenal `nav`, hanya menerima lambda (`bukaDetail`, `bukaForm`, `kembali`, `onSelesai`).

## Dependency tambahan

- `org.jetbrains.androidx.navigation:navigation-compose` di `gradle/libs.versions.toml`
- Plugin `org.jetbrains.kotlin.plugin.serialization` untuk rute bertipe

## Tangkapan layar

## Screenshot Aplikasi

## Screenshot Aplikasi

## Screenshot Aplikasi

<p align="center">
  <img src="./ssberanda.png" width="250" alt="Beranda">
  <img src="./ssform.png" width="250" alt="Form">
  <img src="./ssprofil.png" width="250" alt="Profil">
  <img src="./ssasisten.png" width="250" alt="Asisten">
</p>
