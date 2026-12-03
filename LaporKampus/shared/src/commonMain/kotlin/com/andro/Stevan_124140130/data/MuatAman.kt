package com.andro.Stevan_124140130.data

import com.andro.Stevan_124140130.model.Laporan
import com.andro.Stevan_124140130.model.ringkas
import kotlinx.coroutines.CancellationException

val sumber: Sumber<Laporan> = SumberLaporanPalsu()

suspend fun muatAman(id: Int): String =
    try {
        require(id > 0) { "id harus positif" }
        sumber.ambil(id).ringkas()
    } catch (e: CancellationException) {
        throw e // pembatalan jangan ditelan
    } catch (e: Exception) {
        "Gagal memuat laporan #$id"
    }
