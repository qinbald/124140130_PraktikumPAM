package com.andro.Stevan_124140130.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andro.Stevan_124140130.data.Sumber
import com.andro.Stevan_124140130.data.SumberLaporanPalsu
import com.andro.Stevan_124140130.data.pesanUntuk
import com.andro.Stevan_124140130.model.Laporan
import com.andro.Stevan_124140130.model.StatusLaporan
import io.ktor.client.plugins.ClientRequestException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
    data class Gagal(val pesan: String) : DetailUiState()
}

class DetailViewModel(
    private val id: Int,
    private val sumber: Sumber<Laporan> = SumberLaporanPalsu()
) : ViewModel() {
    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Memuat
            _uiState.value = try {
                DetailUiState.Ada(sumber.ambil(id))
            } catch (e: CancellationException) {
                throw e
            } catch (e: ClientRequestException) {
                if (e.response.status.value == 404) DetailUiState.TidakDitemukan
                else DetailUiState.Gagal(pesanUntuk(e))
            } catch (e: Exception) {
                DetailUiState.Gagal(pesanUntuk(e))
            }
        }
    }

    fun ubahStatus(statusBaru: StatusLaporan) {
        val sekarang = _uiState.value
        if (sekarang is DetailUiState.Ada) {
            _uiState.value = DetailUiState.Ada(sekarang.laporan.copy(status = statusBaru))
        }
    }
}
