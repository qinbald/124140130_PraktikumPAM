package com.andro.Stevan_124140130.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andro.Stevan_124140130.model.StatusLaporan
import com.andro.Stevan_124140130.model.label

@Composable
fun LabelStatus(status: StatusLaporan, modifier: Modifier = Modifier) {
    val bgColor = when (status) {
        StatusLaporan.Baru -> Color(0xFF757575)
        is StatusLaporan.Diproses -> Color(0xFFF9A825)
        is StatusLaporan.Selesai -> Color(0xFF2E7D32)
        is StatusLaporan.Ditolak -> Color(0xFFC62828)
    }

    Text(
        text = status.label(),
        color = Color.White,
        fontSize = 12.sp,
        modifier = modifier
            .background(color = bgColor, shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}
