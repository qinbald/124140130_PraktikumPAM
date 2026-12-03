package com.andro.Stevan_124140130.data

import com.andro.Stevan_124140130.model.Laporan
import com.andro.Stevan_124140130.model.StatusLaporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface Sumber<T> {
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
}

fun contohLaporan(id: Int) = Laporan(id, "Proyektor mati", "GKU 1 R201", null)

class SumberLaporanPalsu : Sumber<Laporan> {
    override suspend fun ambil(id: Int): Laporan {
        delay(1000)
        return contohLaporan(id)
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        val dasar = contohLaporan(id)
        emit(dasar.copy(status = StatusLaporan.Baru))
        delay(1000)
        emit(dasar.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(1000)
        emit(dasar.copy(status = StatusLaporan.Selesai("Lampu proyektor diganti")))
    }
}
