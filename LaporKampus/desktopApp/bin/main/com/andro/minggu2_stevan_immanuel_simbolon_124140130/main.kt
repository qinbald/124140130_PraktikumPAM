package com.andro.minggu2_stevan_immanuel_simbolon_124140130

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.andro.Stevan_124140130.App
import com.andro.Stevan_124140130.data.DriverFactory

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampus",
    ) {
        App(DriverFactory())
    }
}