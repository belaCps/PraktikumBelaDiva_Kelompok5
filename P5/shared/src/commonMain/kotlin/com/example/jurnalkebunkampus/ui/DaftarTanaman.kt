package com.example.jurnalkebunkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jurnalkebunkampus.model.Tanaman

// LazyColumn hanya menggambar kartu yang sedang terlihat; key membantu Compose mengenali item
@Composable
fun DaftarTanaman(
    semua: List<Tanaman>,
    onPilih: (Tanaman) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp // ruang agar item terakhir tidak tertutup FAB
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { tanaman ->
            KartuTanaman(tanaman, onKlik = { onPilih(tanaman) })
        }
    }
}
