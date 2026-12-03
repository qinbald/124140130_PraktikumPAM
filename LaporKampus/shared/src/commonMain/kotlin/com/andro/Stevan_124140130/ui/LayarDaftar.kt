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
import com.andro.Stevan_124140130.model.StatusLaporan

@Composable
fun LayarDaftar(semua: List<Laporan>) {
    val belumSelesaiTerbaru = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${belumSelesaiTerbaru.size} laporan aktif", color = Color.Gray)

        val tampil = belumSelesaiTerbaru.take(3)
        // Cara 1: pakai nilai default (ringkas = false, onKlik = {})
        if (tampil.isNotEmpty()) KartuLaporan(tampil[0])
        // Cara 2: named argument ringkas = true (lokasi disembunyikan)
        if (tampil.size > 1) KartuLaporan(tampil[1], ringkas = true)
        // Cara 3: trailing lambda untuk onKlik
        if (tampil.size > 2) KartuLaporan(tampil[2]) { println("Klik: ${tampil[2].judul}") }
    }
}
