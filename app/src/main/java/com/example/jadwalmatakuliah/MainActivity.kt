package com.example.jadwalmatakuliah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jadwalmatakuliah.ui.theme.JadwalMataKuliahTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JadwalMataKuliahTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JadwalKuliahApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JadwalKuliahApp(modifier: Modifier = Modifier) {
    val jadwalList = JadwalData.jadwalList
    var searchQuery by remember { mutableStateOf("") }

    // Logika filter yang lebih lengkap: bisa mencari hari, matkul, dosen, dll.
    val filteredList = if (searchQuery.isBlank()) {
        jadwalList
    } else {
        jadwalList.filter { jadwal ->
            jadwal.hari.contains(searchQuery, ignoreCase = true) ||
                    jadwal.matakuliah.contains(searchQuery, ignoreCase = true) ||
                    jadwal.dosen.contains(searchQuery, ignoreCase = true) ||
                    jadwal.kodeMk.contains(searchQuery, ignoreCase = true)
        }
    }

    Column(modifier = modifier.padding(16.dp)) {
        // Search Bar yang lebih modern
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Cari jadwal (hari, matkul, dosen)") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Daftar Jadwal dalam bentuk LazyColumn (lebih efisien)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp) // Memberi jarak antar Card
        ) {
            items(filteredList) { jadwal ->
                JadwalItemCard(jadwal = jadwal)
            }
        }
    }
}

// Fungsi untuk mendapatkan warna berdasarkan hari
@Composable
fun getColorForDay(hari: String): Color {
    return when (hari.lowercase()) {
        "senin" -> Color(0xFFE8F5E9) // Hijau Muda
        "selasa" -> Color(0xFFE3F2FD) // Biru Muda
        "rabu" -> Color(0xFFFFF8E1) // Kuning Muda
        "kamis" -> Color(0xFFF3E5F5) // Ungu Muda
        "jumat" -> Color(0xFFFBE9E7) // Oranye Muda
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
}

@Composable
fun JadwalItemCard(jadwal: Jadwal) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = getColorForDay(jadwal.hari) // Atur warna Card
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Baris untuk Hari dan Jam
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = jadwal.hari,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    text = jadwal.jam,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Informasi Matakuliah dan Kode
            Text(
                text = jadwal.matakuliah,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Kode: ${jadwal.kodeMk}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Informasi Dosen dan Ruang
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Kolom untuk Dosen (mengambil sisa ruang)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Dosen",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    Text(
                        text = jadwal.dosen,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                // Kolom untuk Ruang
                Column {
                    Text(
                        text = "Ruang",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    Text(
                        text = jadwal.ruang,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun JadwalKuliahAppPreview() {
    JadwalMataKuliahTheme {
        JadwalKuliahApp()
    }
}

@Preview(showBackground = true)
@Composable
fun JadwalItemCardPreview() {
    JadwalMataKuliahTheme {
        JadwalItemCard(
            jadwal = Jadwal("Senin", "08:00 - 10:00", "Pemrograman Mobile", "Dr. Keren, S.Kom, M.Kom", "Lab Mantap", "PM101")
        )
    }
}
