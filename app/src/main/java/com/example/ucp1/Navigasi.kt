package com.example.ucp1


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ucp1.view.HalamanUtama
import com.example.ucp1.view.FormBuku
import com.example.ucp1.view.TampilData

enum class Halaman {
    Welcome,
    TampilData,
    FormBuku
}

@Composable
fun DataApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Halaman.Welcome.name,
        modifier = modifier
    ) {
        composable(route = Halaman.Welcome.name) {
            HalamanUtama(
                onSubmitClick = {
                    navController.navigate(Halaman.TampilData.name)
                }
            )
        }
        composable(route = Halaman.TampilData.name) {
            TampilData(
                judulBuku = "Bumi",
                kondisiBuku = "Baik",
                jenisBuku = "Fiksi",
                lokasiRak = "A1",
                onBerandaClick = {
                    navController.navigate(Halaman.Welcome.name) {
                        popUpTo(Halaman.Welcome.name) { inclusive = true }
                    }
                },
                onFormulirClick = {
                    navController.navigate(Halaman.FormBuku.name)
                }
            )
        }


        composable(route = Halaman.FormBuku.name) {
            FormBuku(
                onSubmitClick = {
                    navController.navigate(Halaman.TampilData.name)
                }
            )
        }

        composable(
            route = "${Halaman.TampilData.name}/{judul}/{kb}/{jenis}/{lokasi}",
            arguments = listOf(
                navArgument("Judul") { defaultValue = "-" },
                navArgument("kb") { defaultValue = "-" },
                navArgument("jenis") { defaultValue = "-" },
                navArgument("lokasi") { defaultValue = "-" }
            )
        ) { backStackEntry ->
            val judul = backStackEntry.arguments?.getString("judul") ?: "-"
            val kb = backStackEntry.arguments?.getString("kb") ?: "-"
            val jenis = backStackEntry.arguments?.getString("jenis") ?: "-"
            val lokasi = backStackEntry.arguments?.getString("lokasi") ?: "-"

            TampilData(
                judulBuku = judul,
                kondisiBuku = kb,
                jenisBuku = jenis,
                lokasiRak = lokasi,
                onBerandaClick = {
                    navController.navigate(Halaman.Welcome.name) {
                        popUpTo(Halaman.Welcome.name) { inclusive = true }
                    }
                },
                onFormulirClick = {
                    navController.navigate(Halaman.FormBuku.name)
                }
            )
        }
    }
}


