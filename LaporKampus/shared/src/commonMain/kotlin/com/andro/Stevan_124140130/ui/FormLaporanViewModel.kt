package com.andro.Stevan_124140130.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andro.Stevan_124140130.data.PenyimpananLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun kirim() {
        val sekarang = _uiState.value
        if (!sekarang.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            delay(800)
            PenyimpananLaporan.tambah(sekarang.judul, sekarang.lokasi)
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }
}
