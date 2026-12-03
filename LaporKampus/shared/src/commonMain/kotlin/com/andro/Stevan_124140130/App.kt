package com.andro.Stevan_124140130

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.andro.Stevan_124140130.model.Laporan
import com.andro.Stevan_124140130.model.StatusLaporan
import com.andro.Stevan_124140130.ui.LayarDaftar

@Composable
fun App() {
    val daftar200 = List(200) { index ->
        val id = index + 1
        val status = when (id % 3) {
            1 -> StatusLaporan.Baru
            2 -> StatusLaporan.Diproses("Pak Joko")
            else -> StatusLaporan.Selesai("Sudah ditangani")
        }
        Laporan(id, "Laporan #$id", "GKU ${(id % 3) + 1} R${100 + id}", null, status)
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            LayarDaftar(semua = daftar200)
        }
    }
}
