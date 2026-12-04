package com.andro.Stevan_124140130.ui

import com.andro.Stevan_124140130.model.Laporan

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val laporan: List<Laporan>) : DaftarUiState
    data object Kosong : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
