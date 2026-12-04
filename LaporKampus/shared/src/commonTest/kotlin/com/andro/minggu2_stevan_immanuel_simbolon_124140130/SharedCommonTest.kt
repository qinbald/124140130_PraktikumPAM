package com.andro.minggu2_stevan_immanuel_simbolon_124140130

import com.andro.Stevan_124140130.artiStatus
import com.andro.Stevan_124140130.data.muatAman
import com.andro.Stevan_124140130.data.pantauStatus
import com.andro.Stevan_124140130.model.StatusLaporan
import com.andro.Stevan_124140130.model.label
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class SharedCommonTest {

    @Test
    fun testMuatAmanValidId() = runTest {
        val hasil = muatAman(7)
        assertTrue(hasil.isNotBlank())
        assertTrue(!hasil.startsWith("Gagal memuat"))
    }

    @Test
    fun testMuatAmanInvalidId() = runTest {
        val hasil = muatAman(0)
        assertEquals("Gagal memuat laporan #0", hasil)
    }

    @Test
    fun testPantauStatusFlow() = runTest {
        val statuses = pantauStatus(7).toList()
        assertEquals(3, statuses.size)
        assertTrue(statuses.first() is StatusLaporan.Baru)
        assertTrue(statuses.last() is StatusLaporan.Selesai)
        assertTrue(statuses.last().label().isNotBlank())
    }

    @Test
    fun testArtiStatus() {
        assertEquals("berhasil", artiStatus(200))
        assertEquals("dialihkan", artiStatus(301))
        assertEquals("permintaan kita keliru", artiStatus(404))
        assertEquals("server bermasalah", artiStatus(503))
    }
}
