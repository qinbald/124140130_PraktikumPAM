package com.andro.Stevan_124140130

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.andro.Stevan_124140130.model.Laporan
import com.andro.Stevan_124140130.model.StatusLaporan
import com.andro.Stevan_124140130.ui.FotoLaporan

@Composable
fun App() {
    val daftarContoh = listOf(
        Laporan(1, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru),
        Laporan(2, "AC tidak dingin", "Gedung C R104", null, StatusLaporan.Diproses("Pak Joko")),
        Laporan(3, "Keran toilet bocor", "Asrama TB 2", null, StatusLaporan.Selesai("Sudah diganti"))
    )

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FotoLaporan(laporan = daftarContoh.first())
            }
        }
    }
}
