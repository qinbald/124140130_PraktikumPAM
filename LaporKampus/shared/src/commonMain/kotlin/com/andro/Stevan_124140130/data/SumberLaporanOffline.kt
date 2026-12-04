package com.andro.Stevan_124140130.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.andro.Stevan124140130.db.LaporanEntity
import com.andro.Stevan_124140130.db.LaporKampusDb
import com.andro.Stevan_124140130.model.Laporan
import com.andro.Stevan_124140130.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

fun pantauSemua(db: LaporKampusDb): Flow<List<Laporan>> =
    db.laporanQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.IO)
        .map { daftar -> daftar.map { it.keLaporan() } }

private fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai("")
        else -> StatusLaporan.Baru
    }
)

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) {
    fun pantauSemua(): Flow<List<Laporan>> = pantauSemua(db)

    suspend fun segarkan() {
        val dariServer = api.semua()
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach {
                val laporan = it.keLaporan()
                db.laporanQueries.simpan(
                    it.id.toLong(),
                    laporan.judul,
                    laporan.lokasi,
                    it.status,
                    it.petugas
                )
            }
        }
    }
}
