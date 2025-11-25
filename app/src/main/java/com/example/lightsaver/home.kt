package com.example.lightsaver

import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.* // PENTING: Untuk remember dan mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Import Tambahan untuk Bottom Sheet dan Gambar
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource // Untuk menampilkan gambar
import androidx.compose.ui.text.font.FontWeight

// Ganti 1 dengan ID resource drawable placeholder Anda, misalnya R.drawable.lampu_placeholder
private const val PLACEHOLDER_PHOTO_ID = 1

// --- Definisi Komponen Kamera (Placeholder) ---
// Dalam aplikasi nyata, ini akan menjadi integrasi CameraX menggunakan AndroidView
@Composable
fun CameraPreviewPlaceholder(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.DarkGray), // Mewakili area preview kamera
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Area Preview Kamera Aktif",
            color = Color.White.copy(alpha = 0.7f),
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onHistoryClick: () -> Unit,
    onProceedToForm: () -> Unit,
    capturedPhotoResource: Int,
) {
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showBottomSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Lapor Lampu Kota") },
                actions = {
                    IconButton(onClick = onHistoryClick) {
                        Icon(
                            imageVector = Icons.Filled.History,
                            contentDescription = "Riwayat Laporan"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    showBottomSheet = true
                    scope.launch {
                        sheetState.show()
                    }
                },
                icon = {
                    Icon(
                        imageVector = Icons.Filled.Camera,
                        contentDescription = "Ambil Foto Laporan"
                    )
                },
                text = { Text("LAPOR SEKARANG") },
                modifier = Modifier.padding(bottom = 16.dp)
            )
        },
        floatingActionButtonPosition = FabPosition.Center
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CameraPreviewPlaceholder(
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "Arahkan kamera ke lampu jalan yang rusak dan tekan tombol Lapor.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        if (showBottomSheet) {
            DetectionResultBottomSheet(
                sheetState = sheetState,
                capturedPhotoResource = capturedPhotoResource,
                onConfirmProceed = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                        if (!sheetState.isVisible) {
                            showBottomSheet = false
                            onProceedToForm()
                        }
                    }
                },
                onCancel = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                        if (!sheetState.isVisible) {
                            showBottomSheet = false
                        }
                    }
                }
            )
        }
    }
}