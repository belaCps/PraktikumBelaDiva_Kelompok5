package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

// Ikon sederhana digambar dengan Canvas, jadi tidak perlu library ikon tambahan

@Composable
fun IkonRumah(warna: Color, modifier: Modifier = Modifier) {
    Canvas(modifier.size(24.dp)) {
        val w = size.width; val h = size.height
        val garis = Stroke(width = w * 0.09f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val atap = Path().apply {
            moveTo(w * 0.12f, h * 0.48f); lineTo(w * 0.5f, h * 0.15f); lineTo(w * 0.88f, h * 0.48f)
        }
        drawPath(atap, warna, style = garis)
        val badan = Path().apply {
            moveTo(w * 0.22f, h * 0.42f); lineTo(w * 0.22f, h * 0.85f)
            lineTo(w * 0.78f, h * 0.85f); lineTo(w * 0.78f, h * 0.42f)
        }
        drawPath(badan, warna, style = garis)
        // tunas kecil di depan rumah
        drawLine(warna, Offset(w * 0.5f, h * 0.85f), Offset(w * 0.5f, h * 0.6f), w * 0.08f, StrokeCap.Round)
        drawOval(warna, Offset(w * 0.5f, h * 0.52f), Size(w * 0.16f, h * 0.1f))
    }
}

@Composable
fun IkonAsisten(warna: Color, modifier: Modifier = Modifier) {
    Canvas(modifier.size(24.dp)) {
        val w = size.width; val h = size.height
        // bintang empat sudut (penanda fitur AI)
        fun bintang(cx: Float, cy: Float, r: Float) = Path().apply {
            moveTo(cx, cy - r)
            quadraticTo(cx, cy, cx + r, cy)
            quadraticTo(cx, cy, cx, cy + r)
            quadraticTo(cx, cy, cx - r, cy)
            quadraticTo(cx, cy, cx, cy - r)
            close()
        }
        drawPath(bintang(w * 0.42f, h * 0.55f, w * 0.34f), warna)
        drawPath(bintang(w * 0.8f, h * 0.2f, w * 0.15f), warna)
    }
}

@Composable
fun IkonProfil(warna: Color, modifier: Modifier = Modifier) {
    Canvas(modifier.size(24.dp)) {
        val w = size.width; val h = size.height
        drawCircle(warna, radius = w * 0.18f, center = Offset(w * 0.5f, h * 0.32f))
        drawArc(
            color = warna, startAngle = 180f, sweepAngle = 180f, useCenter = true,
            topLeft = Offset(w * 0.18f, h * 0.58f), size = Size(w * 0.64f, h * 0.6f)
        )
    }
}

@Composable
fun IkonKembali(warna: Color, modifier: Modifier = Modifier) {
    Canvas(modifier.size(24.dp)) {
        val w = size.width; val h = size.height
        val garis = Stroke(width = w * 0.1f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val panah = Path().apply {
            moveTo(w * 0.55f, h * 0.2f); lineTo(w * 0.25f, h * 0.5f); lineTo(w * 0.55f, h * 0.8f)
            moveTo(w * 0.25f, h * 0.5f); lineTo(w * 0.82f, h * 0.5f)
        }
        drawPath(panah, warna, style = garis)
    }
}
