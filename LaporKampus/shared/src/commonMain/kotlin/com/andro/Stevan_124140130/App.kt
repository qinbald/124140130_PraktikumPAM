package com.andro.Stevan_124140130

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.andro.Stevan_124140130.data.PenyimpananLaporan
import com.andro.Stevan_124140130.ui.FormLaporanScreen
import com.andro.Stevan_124140130.ui.LayarDaftar

@Composable
fun App() = MaterialTheme {
    var diForm by remember { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Button(onClick = { diForm = !diForm }) {
                Text(if (diForm) "Lihat daftar" else "Lapor")
            }
            if (diForm) FormLaporanScreen() else LayarDaftar(semua = daftar)
        }
    }
}
