package com.andro.Stevan_124140130.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andro.Stevan124140130.db.DrafQueries
import com.andro.Stevan_124140130.data.Sumber
import com.andro.Stevan_124140130.data.SumberLaporanPalsu
import com.andro.Stevan_124140130.data.pesanUntuk
import com.andro.Stevan_124140130.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan> = SumberLaporanPalsu(),
    private val q: DrafQueries? = null
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        q?.ambilDraf()?.executeAsOneOrNull()?.let { d ->
            _uiState.update { it.copy(judul = d.judul, lokasi = d.lokasi) }
        }
        viewModelScope.launch {
            _uiState.debounce(500).collect { q?.simpanDraf(it.judul, it.lokasi) }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40), galat = null) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks, galat = null) }

    fun kirim() {
        val sekarang = _uiState.value
        if (!sekarang.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, galat = null) }
            try {
                sumber.kirim(
                    Laporan(
                        id = 0,
                        judul = sekarang.judul,
                        lokasi = sekarang.lokasi,
                        fotoUrl = null
                    )
                )
                q?.hapusDraf()
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(sedangMengirim = false, galat = pesanUntuk(e)) }
            }
        }
    }
}
