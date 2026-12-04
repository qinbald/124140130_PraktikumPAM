package com.andro.Stevan_124140130.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andro.Stevan_124140130.data.PenyimpananLaporan
import com.andro.Stevan_124140130.model.StatusLaporan

@Composable
fun LayarDaftar(
    bukaDetail: (Int) -> Unit = {},
    bukaForm: () -> Unit = {}
) {
    val semua by PenyimpananLaporan.daftar.collectAsState()
    val belumSelesaiTerbaru = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("LaporKampus", fontSize = 28.sp)
            Button(onClick = bukaForm) {
                Text("Lapor")
            }
        }
        Text("${belumSelesaiTerbaru.size} laporan aktif", color = Color.Gray)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(belumSelesaiTerbaru, key = { it.id }) { laporan ->
                KartuLaporan(laporan, onKlik = { bukaDetail(laporan.id) })
            }
        }
    }
}
