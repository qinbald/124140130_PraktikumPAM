package com.andro.Stevan_124140130

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.andro.Stevan_124140130.data.muatAman
import com.andro.Stevan_124140130.data.pantauStatus
import com.andro.Stevan_124140130.model.StatusLaporan
import com.andro.Stevan_124140130.model.label
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import com.andro.Stevan_124140130.ui.SapaanPelapor

@Composable
fun App() {
    var ringkasan by remember { mutableStateOf("Memuat laporan...") }
    val statusLog = remember { mutableStateListOf<String>() }

    LaunchedEffect(Unit) {
        ringkasan = muatAman(7)
        pantauStatus(7)
            .map { it.label() }
            .catch { emit("Status tidak bisa dimuat") }
            .collect { statusLog.add(it) }
    }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "LaporKampus",
                    style = MaterialTheme.typography.headlineSmall
                )
                SapaanPelapor(nama = "Stevan")
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Ringkasan Laporan",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = ringkasan)
                    }
                }
                Text(
                    text = "Riwayat Status:",
                    style = MaterialTheme.typography.titleMedium
                )
                statusLog.forEach { item ->
                    Text(text = "• $item")
                }
            }
        }
    }
}
