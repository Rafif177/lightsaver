package com.example.lightsaver

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.google.accompanist.flowlayout.FlowRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmationFormScreen(
    onBackClick: () -> Unit,
    onReportSubmit: (description: String, location: String, category: String) -> Unit
) {
    // State untuk mengelola input user
    var description by remember { mutableStateOf(TextFieldValue("")) }
    var location by remember { mutableStateOf(TextFieldValue("")) }
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    // Data dummy kategori kerusakan
    val categories = listOf("Mati Total", "Berkedip", "Pecah", "Lain-lain")

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Konfirmasi Detail Laporan") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Area Foto Konfirmasi
            Text(
                "Foto Lampu yang Dilaporkan",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(Color.LightGray)
                    .padding(bottom = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Placeholder Foto Lampu")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Input Lokasi Manual
            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Alamat / Lokasi Detail (Cth: Depan No. 45)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Input Keterangan Tambahan
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Keterangan Tambahan (Cth: Lampu sering berkedip saat hujan)") },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Pilihan Kategori Kerusakan (Menggunakan FlowRow untuk tata letak yang rapi)
            Text(
                "Pilih Kategori Kerusakan:",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // CATATAN: Jika 'FlowRow' bermasalah, ganti dengan 'Row' sederhana.
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Tombol Kirim Laporan
            Button(
                onClick = {
                    if (selectedCategory != null && location.text.isNotBlank()) {
                        // Memanggil callback navigasi di MainActivity
                        onReportSubmit(description.text, location.text, selectedCategory!!)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                // Tombol hanya aktif jika kategori sudah dipilih dan lokasi diisi
                enabled = selectedCategory != null && location.text.isNotBlank()
            ) {
                Icon(Icons.Filled.Send, contentDescription = "Kirim")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Kirim Laporan")
            }
        }
    }
}

