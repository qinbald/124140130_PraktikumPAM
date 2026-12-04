package com.andro.Stevan_124140130.data

import com.andro.Stevan_124140130.model.Laporan
import com.andro.Stevan_124140130.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val contohAwal = listOf(
        Laporan(1, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru),
        Laporan(2, "AC tidak dingin", "Gedung C R104", null, StatusLaporan.Diproses("Pak Joko")),
        Laporan(3, "Keran toilet bocor", "Asrama TB 2", null, StatusLaporan.Selesai("Sudah diganti"))
    )

    private val _daftar = MutableStateFlow(contohAwal)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        lama + Laporan(lama.size + 1, judul, lokasi, null)
    }

    fun ubahStatus(id: Int, statusBaru: StatusLaporan) = _daftar.update { lama ->
        lama.map { if (it.id == id) it.copy(status = statusBaru) else it }
    }
}
