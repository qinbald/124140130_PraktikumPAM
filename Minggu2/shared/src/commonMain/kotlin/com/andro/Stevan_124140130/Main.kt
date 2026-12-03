package com.andro.Stevan_124140130

import com.andro.Stevan_124140130.data.muatAman
import com.andro.Stevan_124140130.data.pantauStatus
import com.andro.Stevan_124140130.model.StatusLaporan
import com.andro.Stevan_124140130.model.label
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println(muatAman(7))
    println(muatAman(0))
    pantauStatus(7)
        .onEach { if (it is StatusLaporan.Selesai) error("koneksi putus") }
        .map { it.label() }
        .catch { emit("Status tidak bisa dimuat") }
        .collect { println(it) }
}
