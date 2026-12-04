package com.andro.Stevan_124140130.data

import com.andro.Stevan124140130.db.LaporanEntity
import com.andro.Stevan_124140130.db.LaporKampusDb
import kotlin.test.Test
import kotlin.test.assertEquals

class LaporanDbTest {
    @Test
    fun simpanDuaKaliDanCetakHasil() {
        val driver = DriverFactory().createDriver()
        val db = LaporKampusDb(driver)
        val q = db.laporanQueries

        q.hapusSemua()
        q.simpan(7, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
        q.simpan(8, "Kursi patah", "GKU 2 R305", "Baru", null)

        val semua: List<LaporanEntity> = q.semua().executeAsList()
        val satu: LaporanEntity? = q.byId(7).executeAsOneOrNull()

        println(semua.map { it.judul })
        println(satu?.petugas)

        assertEquals(listOf("Kursi patah", "AC mati"), semua.map { it.judul })
        assertEquals("Pak Joko", satu?.petugas)
        driver.close()
    }
}
