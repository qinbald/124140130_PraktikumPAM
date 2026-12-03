package com.andro.Stevan_124140130

import com.andro.Stevan_124140130.data.ambilLaporan
import com.andro.Stevan_124140130.data.ambilRiwayat
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    launch { println("Notifikasi terkirim") }
    val laporan = async { ambilLaporan(7) }
    val riwayat = async { ambilRiwayat(7) }
    println(laporan.await().judul)
    println(riwayat.await())
}