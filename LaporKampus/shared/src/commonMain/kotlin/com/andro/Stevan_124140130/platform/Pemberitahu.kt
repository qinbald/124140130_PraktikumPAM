package com.andro.Stevan_124140130.platform

interface Pemberitahu {
    fun tampilkan(judul: String, isi: String)
}

class PemberitahuPalsu : Pemberitahu {
    val terkirim = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        terkirim.add("$judul: $isi")
    }
}
