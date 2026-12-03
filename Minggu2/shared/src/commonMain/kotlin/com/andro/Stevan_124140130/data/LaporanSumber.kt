import kotlinx.coroutines.delay

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000)
    return Laporan(id,"Kulkas mati", "GKU", null)
}

suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500)
    return listOf("Dikirim 08:99", "Diterima 09:99")
}