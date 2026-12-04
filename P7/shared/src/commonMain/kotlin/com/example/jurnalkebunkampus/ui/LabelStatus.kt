package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jurnalkebunkampus.model.StatusTanaman

// Label berbentuk pil. when pada sealed class wajib mencakup semua kemungkinan
@Composable
fun LabelStatus(status: StatusTanaman, modifier: Modifier = Modifier) {
    val teks: String
    val latar: Color
    val warnaTeks: Color

    when (status) {
        StatusTanaman.Disemai -> {
            teks = "Disemai"
            latar = Kuning
            warnaTeks = CoklatTua
        }
        is StatusTanaman.Tumbuh -> {
            teks = "Tumbuh ${status.tinggiCm} cm"
            latar = Daun
            warnaTeks = HijauTua
        }
        is StatusTanaman.Dipanen -> {
            teks = "Dipanen ${status.hasilKg} kg"
            latar = Hijau
            warnaTeks = Color.White
        }
    }

    Text(
        text = teks,
        color = warnaTeks,
        fontSize = 12.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = modifier
            .background(latar, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}
