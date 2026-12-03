package com.andro.Stevan_124140130.model

sealed class StatusLaporan {
    data object Baru: StatusLaporan()
    data class Diproses(val petugas: String): StatusLaporan()
    data class Selesai(val catatan: String): StatusLaporan()
    data class Ditolak(val alasan: String): StatusLaporan()
}

fun warna(s: StatusLaporan): String = when(s) {
    StatusLaporan.Baru -> "Abu-abu"
    is StatusLaporan.Diproses -> "Kuning"
    is StatusLaporan.Selesai -> "Hijau"
    is StatusLaporan.Ditolak -> "Merah"
}