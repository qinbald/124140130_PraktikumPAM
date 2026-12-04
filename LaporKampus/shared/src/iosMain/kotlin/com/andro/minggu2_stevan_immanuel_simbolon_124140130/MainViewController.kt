package com.andro.minggu2_stevan_immanuel_simbolon_124140130

import androidx.compose.ui.window.ComposeUIViewController
import com.andro.Stevan_124140130.App
import com.andro.Stevan_124140130.data.DriverFactory

fun MainViewController() = ComposeUIViewController { App(DriverFactory()) }