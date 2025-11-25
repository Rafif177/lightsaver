package com.example.lightsaver

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost // Import NavHost
import androidx.navigation.compose.composable // Import composable
import androidx.navigation.compose.rememberNavController // Import rememberNavController
import com.example.lightsaver.ui.theme.LightsaverTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LightsaverTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LightsaverApp()
                }
            }
        }
    }
}

// 📌 Rute Navigasi
object Destinations {
    const val HOME = "home"
    const val FORM_KONFIRMASI = "form"
    const val RIWAYAT_LAPORAN = "history"
}

@Composable
fun LightsaverApp() {
    // 1. Inisialisasi NavController
    val navController = rememberNavController()

    // Placeholder Gambar
    val dummyPhotoResource = android.R.drawable.ic_menu_gallery

    // 2. NavHost: Mengelola semua destinasi aplikasi
    NavHost(
        navController = navController,
        startDestination = Destinations.HOME, // Layar awal
        modifier = Modifier.fillMaxSize()
    ) {
        // --- 🏠 Destinasi HOME (Layar 1 & 2) ---
        composable(Destinations.HOME) {
            HomeScreen(
                // Aksi: Navigasi ke Layar Riwayat (Layar 4)
                onHistoryClick = { navController.navigate(Destinations.RIWAYAT_LAPORAN) },
                // Aksi: Navigasi ke Form Konfirmasi (Layar 3)
                onProceedToForm = { navController.navigate(Destinations.FORM_KONFIRMASI) },
                capturedPhotoResource = dummyPhotoResource
            )
        }

        // --- 📝 Destinasi FORM KONFIRMASI (Layar 3) ---
        composable(Destinations.FORM_KONFIRMASI) {
            ConfirmationFormScreen(
                onBackClick = { navController.popBackStack() }, // Kembali ke Home
                onReportSubmit = { description, location, category ->
                    // TODO: Implementasi logika pengiriman data ke server/database
                    navController.popBackStack(Destinations.HOME, inclusive = false) // Kembali ke Home
                }
            )
        }

        // --- 📜 Destinasi RIWAYAT LAPORAN (Layar 4) ---
        composable(Destinations.RIWAYAT_LAPORAN) {
            HistoryScreen(
                onBackClick = { navController.popBackStack() } // Kembali ke Home
            )
        }
    }
}
