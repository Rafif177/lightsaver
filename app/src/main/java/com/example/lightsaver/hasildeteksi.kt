package com.example.lightsaver

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource // Ganti dengan library gambar jika menggunakan file nyata
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
// Tambahkan jika Anda menggunakan Material 3
import androidx.compose.material3.ExperimentalMaterial3Api
// Import untuk ModalBottomSheetLayout
import androidx.compose.material3.SheetState
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetectionResultBottomSheet(
    sheetState: SheetState,
    onConfirmProceed: () -> Unit,
    onCancel: () -> Unit,
    capturedPhotoResource: Int // Placeholder
) {
    ModalBottomSheet(
        onDismissRequest = {
            onCancel() // Tutup sheet jika di-dismiss
        },
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Hasil Deteksi Awal",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Divider(modifier = Modifier.padding(vertical = 8.dp))

            // Placeholder Gambar (Harap Ganti)
            Image(
                // Harap ganti dengan resource ID gambar atau mekanisme tampilan bitmap yang sebenarnya
                painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                contentDescription = "Foto yang diambil",
                modifier = Modifier
                    .height(200.dp)
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            )

            Text(
                "Sistem mendeteksi adanya objek mirip lampu jalan.",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Text(
                "Apakah Anda ingin melanjutkan pelaporan kerusakan lampu ini?",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 16.dp, bottom = 24.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Ulangi Foto")
                }

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    onClick = onConfirmProceed,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Lanjut Konfirmasi")
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}