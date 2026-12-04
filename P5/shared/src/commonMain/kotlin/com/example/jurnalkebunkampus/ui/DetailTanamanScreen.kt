package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jurnalkebunkampus.model.Tanaman
import com.example.jurnalkebunkampus.model.label
import com.example.jurnalkebunkampus.model.teksFoto

// Layar detail tidak kenal nav: hanya menerima state dan lambda kembali
@Composable
fun DetailTanamanScreen(
    state: DetailUiState,
    kembali: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        KepalaLayar(
            judul = (state as? DetailUiState.Ditemukan)?.tanaman?.nama ?: "Detail tanaman",
            subjudul = (state as? DetailUiState.Ditemukan)?.tanaman?.let { "#${it.id} · ${it.jenis}" },
            kembali = kembali
        )
        when (state) {
            DetailUiState.Memuat -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Hijau)
                    Text("Memuat", color = Color.Gray, modifier = Modifier.padding(top = 12.dp))
                }
            }
            DetailUiState.TidakDitemukan -> Box(
                Modifier.fillMaxSize().padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Tanaman tidak ditemukan", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Button(
                        onClick = kembali,
                        colors = ButtonDefaults.buttonColors(containerColor = Hijau),
                        modifier = Modifier.padding(top = 12.dp)
                    ) { Text("Kembali ke daftar") }
                }
            }
            is DetailUiState.Ditemukan -> IsiDetail(state.tanaman)
        }
    }
}

@Composable
private fun IsiDetail(t: Tanaman) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Status", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    LabelStatus(t.status)
                }
                Text(t.status.label(), color = HijauTua)
            }
        }
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                BarisInfo("Jenis", t.jenis)
                BarisInfo("Lokasi", t.petak)
                BarisInfo("Tanggal tanam", t.tanggalTanam)
                BarisInfo("Penanggung jawab", t.penanggungJawab)
                BarisInfo("Foto", t.teksFoto())
            }
        }
    }
}

@Composable
private fun BarisInfo(label: String, isi: String) {
    Column {
        Text(label, color = Color.Gray, fontSize = 12.sp)
        Text(isi, fontSize = 15.sp)
    }
}
