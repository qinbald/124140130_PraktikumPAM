package com.andro.Stevan_124140130.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andro.Stevan_124140130.data.PenyimpananLaporan

@Composable
fun LayarDetail(
    id: Int,
    kembali: () -> Unit
) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    val laporan = daftar.find { it.id == id }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Detail Laporan #$id", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        if (laporan != null) {
            Text(laporan.judul, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text("Lokasi: ${laporan.lokasi}", color = Color.Gray)
            LabelStatus(laporan.status)
        } else {
            Text("Laporan dengan ID $id tidak ditemukan.", color = Color.Gray)
        }
        Button(onClick = kembali) {
            Text("Kembali")
        }
    }
}
