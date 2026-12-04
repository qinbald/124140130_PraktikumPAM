package com.andro.Stevan_124140130

import com.andro.Stevan_124140130.data.muatAman
import com.andro.Stevan_124140130.data.pantauStatus
import com.andro.Stevan_124140130.model.StatusLaporan
import com.andro.Stevan_124140130.model.label
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun artiStatus(kode: Int): String = when (kode / 100) {
    2 -> "berhasil"
    3 -> "dialihkan"
    4 -> "permintaan kita keliru"
    5 -> "server bermasalah"
    else -> "lainnya"
}

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) aksi(i)
}

fun main() = runBlocking {
    ulangi(3) { println("Laporan ke-$it") }
    println(muatAman(7))
    println(muatAman(0))
    pantauStatus(7)
        .onEach { if (it is StatusLaporan.Selesai) error("koneksi putus") }
        .map { it.label() }
        .catch { emit("Status tidak bisa dimuat") }
        .collect { println(it) }
    for (kode in listOf(200, 201, 301, 404, 503)) {
        println("$kode: ${artiStatus(kode)}")
    }
}
