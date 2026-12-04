package com.andro.Stevan_124140130.data

import com.andro.Stevan_124140130.model.Laporan
import kotlinx.coroutines.flow.flow

class SumberLaporanJaringan(private val api: LaporanApi) : Sumber<Laporan> {
    override suspend fun semua() = api.semua().map { it.keLaporan() }
    override suspend fun ambil(id: Int) = api.ambil(id).keLaporan()
    override fun pantau(id: Int) = flow { emit(ambil(id)) }
    override suspend fun kirim(baru: Laporan) =
        api.kirim(LaporanBaruDto(baru.judul, baru.lokasi)).keLaporan()
}
