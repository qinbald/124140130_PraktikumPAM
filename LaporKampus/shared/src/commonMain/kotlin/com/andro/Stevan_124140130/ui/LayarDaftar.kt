package com.andro.Stevan_124140130.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andro.Stevan_124140130.model.Laporan

@Composable
fun LayarDaftar(semua: List<Laporan>) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)

        val tiga = semua.take(3)
        // Cara 1: pakai nilai default (ringkas = false, onKlik = {})
        if (tiga.isNotEmpty()) KartuLaporan(tiga[0])
        // Cara 2: named argument ringkas = true (lokasi disembunyikan)
        if (tiga.size > 1) KartuLaporan(tiga[1], ringkas = true)
        // Cara 3: trailing lambda untuk onKlik
        if (tiga.size > 2) KartuLaporan(tiga[2]) { println("Klik: ${tiga[2].judul}") }
    }
}
