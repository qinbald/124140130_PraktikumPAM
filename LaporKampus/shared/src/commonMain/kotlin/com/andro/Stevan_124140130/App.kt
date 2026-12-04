package com.andro.Stevan_124140130

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.andro.Stevan124140130.db.LaporanEntity
import com.andro.Stevan_124140130.data.DriverFactory
import com.andro.Stevan_124140130.data.LaporanApi
import com.andro.Stevan_124140130.data.SumberLaporanJaringan
import com.andro.Stevan_124140130.data.buatClient
import com.andro.Stevan_124140130.db.LaporKampusDb
import com.andro.Stevan_124140130.ui.DaftarScreen
import com.andro.Stevan_124140130.ui.DaftarViewModel
import com.andro.Stevan_124140130.ui.DetailViewModel
import com.andro.Stevan_124140130.ui.FormLaporanScreen
import com.andro.Stevan_124140130.ui.FormLaporanViewModel
import com.andro.Stevan_124140130.ui.LayarAsisten
import com.andro.Stevan_124140130.ui.LayarDetail
import com.andro.Stevan_124140130.ui.LayarProfil

@Composable
fun App(driverFactory: DriverFactory) = MaterialTheme {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val q = remember { db.laporanQueries }

    LaunchedEffect(Unit) {
        q.simpan(7, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
        q.simpan(8, "Kursi patah", "GKU 2 R305", "Baru", null)

        val semua: List<LaporanEntity> = q.semua().executeAsList()
        val satu: LaporanEntity? = q.byId(7).executeAsOneOrNull()
        println(semua.map { it.judul })
        println(satu?.petugas)
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        LaporKampusApp()
    }
}

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()
    val sumber = remember { SumberLaporanJaringan(LaporanApi(buatClient())) }
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding)
        ) {
            composable<RuteBeranda> {
                val vm = viewModel { DaftarViewModel(sumber) }
                DaftarScreen(
                    vm = vm,
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id, sumber) }
                val state by vm.uiState.collectAsState()
                LayarDetail(
                    state = state,
                    kembali = { nav.popBackStack() },
                    onUbahStatus = vm::ubahStatus,
                    onCobaLagi = vm::muat
                )
            }
            composable<RuteForm> {
                val vm = viewModel { FormLaporanViewModel(sumber) }
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                    vm = vm
                )
            }
            composable<RuteAsisten> {
                LayarAsisten()
            }
            composable<RuteProfil> {
                LayarProfil()
            }
        }
    }
}
