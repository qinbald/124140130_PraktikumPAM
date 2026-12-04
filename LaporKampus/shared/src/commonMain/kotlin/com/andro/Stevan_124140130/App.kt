package com.andro.Stevan_124140130

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.andro.Stevan_124140130.ui.FormLaporanScreen
import com.andro.Stevan_124140130.ui.LayarDaftar
import com.andro.Stevan_124140130.ui.LayarDetail

@Composable
fun App() = MaterialTheme {
    Surface(modifier = Modifier.fillMaxSize()) {
        LaporKampusApp()
    }
}

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = RuteBeranda) {
        composable<RuteBeranda> {
            LayarDaftar(
                bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                bukaForm = { nav.navigate(RuteForm) }
            )
        }
        composable<RuteDetail> { entry ->
            val rute: RuteDetail = entry.toRoute()
            LayarDetail(id = rute.id, kembali = { nav.popBackStack() })
        }
        composable<RuteForm> {
            FormLaporanScreen(selesai = { nav.popBackStack() })
        }
    }
}
