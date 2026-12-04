package com.andro.Stevan_124140130.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val kategori: String,
    val gedung: String,
    val urgensi: String,
    val alasan: String = ""
)
