package com.example.jurnalkebunkampus

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Palet warna kebun
private val HijauTua = Color(0xFF1B5E20)
private val Hijau = Color(0xFF2E7D32)
private val HijauMuda = Color(0xFF66BB6A)
private val Daun = Color(0xFFC8E6C9)
private val Krem = Color(0xFFF1F8E9)

private val TemaKebun = lightColorScheme(
    primary = Hijau,
    onPrimary = Color.White,
    secondary = HijauMuda,
    background = Krem,
    surface = Color.White
)

private val anggota = listOf(
    "Divania Rosanti Carviogriffa Munthe (124140027)", "Bela Citra Permata Sari (124140051)"
)

@Composable
fun App() {
    MaterialTheme(colorScheme = TemaKebun) {
        var tampil by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Krem)
                .verticalScroll(rememberScrollState())
        ) {
            // ===== Header =====
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(HijauTua, Hijau)))
                    .safeContentPadding()
                    .padding(vertical = 32.dp, horizontal = 24.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        IkonTunas(Modifier.size(40.dp))
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "JurnalKebunKampus",
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Catat tumbuhnya, rawat kebunnya",
                        color = Daun,
                        fontSize = 14.sp
                    )
                }
            }

            // ===== Isi =====
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Kartu platform
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            "Info Platform",
                            color = HijauTua,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Tekan tombol untuk melihat di mana aplikasi ini berjalan.",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { tampil = !tampil },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Hijau)
                        ) {
                            Text(if (tampil) "Sembunyikan" else "Cek platform")
                        }
                        AnimatedVisibility(tampil) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 12.dp)
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Daun)
                                    .padding(14.dp)
                            ) {
                                Text(
                                    "JurnalKebunKampus berjalan di: ${Greeting().greet()}",
                                    color = HijauTua,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }

                // Kartu anggota
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            "Tentang Kelompok",
                            color = HijauTua,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(12.dp))
                        anggota.forEachIndexed { i, nama ->
                            Row(
                                modifier = Modifier.padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(HijauMuda),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "${i + 1}",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                Text(nama, fontSize = 15.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

// Ikon tunas digambar sendiri, tanpa emoji
@Composable
private fun IkonTunas(modifier: Modifier = Modifier, warna: Color = Color.White) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height

        // Batang
        drawLine(
            color = warna,
            start = Offset(w * 0.5f, h * 0.92f),
            end = Offset(w * 0.5f, h * 0.42f),
            strokeWidth = w * 0.08f,
            cap = StrokeCap.Round
        )

        // Daun kiri
        val daunKiri = Path().apply {
            moveTo(w * 0.5f, h * 0.6f)
            cubicTo(w * 0.3f, h * 0.62f, w * 0.08f, h * 0.48f, w * 0.1f, h * 0.24f)
            cubicTo(w * 0.32f, h * 0.2f, w * 0.5f, h * 0.36f, w * 0.5f, h * 0.6f)
            close()
        }
        drawPath(daunKiri, warna)

        // Daun kanan
        val daunKanan = Path().apply {
            moveTo(w * 0.5f, h * 0.48f)
            cubicTo(w * 0.7f, h * 0.5f, w * 0.92f, h * 0.36f, w * 0.9f, h * 0.1f)
            cubicTo(w * 0.66f, h * 0.06f, w * 0.5f, h * 0.24f, w * 0.5f, h * 0.48f)
            close()
        }
        drawPath(daunKanan, warna)
    }
}