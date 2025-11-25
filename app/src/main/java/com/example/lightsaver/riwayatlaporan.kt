package com.example.lightsaver

import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// --- Data Model Dummy ---
data class Report(
    val id: String,
    val date: String,
    val location: String,
    val status: ReportStatus,
    val description: String
)

enum class ReportStatus {
    PENDING, ON_PROGRESS, COMPLETED, REJECTED
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(onBackClick: () -> Unit) {
    // ⚠️ Data Dummy untuk Simulasi
    val reports = remember { getDummyReports() }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Riwayat Laporan Anda") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { paddingValues ->
        // LazyColumn hanya me-render item yang terlihat
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(reports) { report ->
                ReportListItem(report = report)
            }
        }
    }
}

@Composable
fun ReportListItem(report: Report) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp),
        onClick = { /* TODO: Aksi untuk melihat detail laporan */ }
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header dan Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Laporan #${report.id}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                // Chip Status
                StatusChip(reportStatus = report.status)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Detail Laporan
            Text(
                text = report.location,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "Dilaporkan: ${report.date}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Keterangan: ${report.description}",
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


@Composable
fun StatusChip(reportStatus: ReportStatus) {
    val color = when (reportStatus) {
        ReportStatus.PENDING -> Color(0xFFFFA000) // Amber
        ReportStatus.ON_PROGRESS -> Color(0xFF1976D2) // Biru
        ReportStatus.COMPLETED -> Color(0xFF388E3C) // Hijau
        ReportStatus.REJECTED -> Color(0xFFD32F2F) // Merah
    }

    Card(
        shape = MaterialTheme.shapes.small,
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Text(
            text = reportStatus.name.replace("_", " "),
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
        )
    }
}

fun getDummyReports(): List<Report> {
    return listOf(
        Report("001", "25 Nov 2025", "Jl. Sudirman, Depan Pos 1", ReportStatus.COMPLETED, "Lampu mati total, sudah diganti baru."),
        Report("002", "24 Nov 2025", "Perempatan Blok M", ReportStatus.ON_PROGRESS, "Lampu berkedip sejak malam. Tim sedang menuju lokasi."),
        Report("003", "23 Nov 2025", "Belakang Balai Kota", ReportStatus.PENDING, "Lampu pecah akibat vandalisme."),
        Report("004", "20 Nov 2025", "Taman Kota Utama", ReportStatus.REJECTED, "Tidak ditemukan kerusakan, laporan ditolak.")
    )
}