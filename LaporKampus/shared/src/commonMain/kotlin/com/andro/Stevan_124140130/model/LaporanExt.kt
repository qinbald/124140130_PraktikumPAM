package com.andro.Stevan_124140130.model

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Alasan: $alasan"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"
fun Laporan.adaFoto(): Boolean = !fotoUrl.isNullOrBlank()