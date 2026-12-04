package com.andro.Stevan_124140130.data

import com.andro.Stevan_124140130.model.Laporan
import com.andro.Stevan_124140130.model.StatusLaporan
import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val title: String = "",
    val body: String = "",
    val userId: Int = 1,
    val judul: String = "",
    val lokasi: String = "",
    val status: String = "Baru",
    val petugas: String? = null,
    val catatan: String? = null
)

@Serializable
data class LaporanBaruDto(
    val title: String,
    val body: String,
    val userId: Int = 1
)

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul.ifBlank { title.replaceFirstChar { it.uppercase() } },
    lokasi = lokasi.ifBlank { "Gedung $userId" },
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        else -> StatusLaporan.Baru
    }
)
