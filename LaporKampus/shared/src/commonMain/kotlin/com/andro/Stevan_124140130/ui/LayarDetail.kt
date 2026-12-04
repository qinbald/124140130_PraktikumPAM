package com.andro.Stevan_124140130.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andro.Stevan_124140130.model.StatusLaporan

@Composable
fun LayarDetail(
    state: DetailUiState,
    kembali: () -> Unit,
    onUbahStatus: (StatusLaporan) -> Unit = {},
    onCobaLagi: () -> Unit = {}
) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextButton(onClick = kembali) { Text("Kembali") }
        when (state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            DetailUiState.TidakDitemukan -> Text("Laporan tidak ditemukan")
            is DetailUiState.Gagal -> PesanGagal(state.pesan, onCobaLagi)
            is DetailUiState.Ada -> {
                Text(state.laporan.judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(state.laporan.lokasi, color = Color.Gray)
                LabelStatus(state.laporan.status)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { onUbahStatus(StatusLaporan.Diproses("Petugas Kampus")) }) {
                        Text("Proses")
                    }
                    Button(onClick = { onUbahStatus(StatusLaporan.Selesai("Sudah ditangani")) }) {
                        Text("Selesai")
                    }
                }
            }
        }
    }
}
