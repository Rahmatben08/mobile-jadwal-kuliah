package com.example.jadwalmatakuliah

// Definisikan kelas data untuk merepresentasikan satu jadwal
data class Jadwal(
    val hari: String,
    val jam: String,
    val matakuliah: String,
    val dosen: String,
    val ruang: String,
    // Tambahkan kode MK untuk informasi tambahan jika perlu
    val kodeMk: String
)

// Objek untuk menampung daftar data jadwal yang sudah diperbarui
object JadwalData {
    val jadwalList = listOf(
        // JADWAL HARI SENIN
        Jadwal("Senin", "07:00 - 08:40", "Bahasa Inggris III", "Agus Dinata, S.Pd., M.Pd", "R.Kelas 3", "MP201303"),
        Jadwal("Senin", "08:40 - 09:30", "Dasar-Dasar Ekonomi", "M. Arief Rahman, S.E., M.M.", "R.Kelas 3", "MP201311"),
        Jadwal("Senin", "10:00 - 12:30", "Praktikum Pemrograman Mobile", "Desti Destiansari Istinabiyyah, S.Si., M.Kom.", "R.Kelas 3", "MF202315"),

        // JADWAL HARI SELASA
        Jadwal("Selasa", "07:00 - 09:30", "Manajemen Perusahaan", "Egga Asoka., S.Si., M.M.S.I.", "R.Kelas 3", "MF201317"),
        Jadwal("Selasa", "10:00 - 12:30", "Praktikum Basis Data 1", "Meilyena Winda Perdana.", "R.Kelas 3", "MF202310"),

        // JADWAL HARI RABU
        Jadwal("Rabu", "07:00 - 08:40", "Pemrograman Mobile", "Ahmad Zarkasih, S.Kom.,M.Kom", "R.Kelas 3", "MF201322"),
        Jadwal("Rabu", "08:40 - 10:50", "Matematika Diskrit", "Wanda Septian., S.M., M.M.", "R.Kelas 3", "MF201316"),
        Jadwal("Rabu", "10:50 - 12:30", "Basis Data I", "Andre Hariza Putra, S.Kom., M.Kom", "R.Kelas 3", "MF201318"),

        // JADWAL HARI KAMIS
        Jadwal("Kamis", "07:00 - 08:40", "Pemrograman Berorientasi Objek", "Denny Alfian, S.Kom., M.Kom", "R.Kelas 3", "MF201319"),
        Jadwal("Kamis", "08:40 - 11:40", "Praktikum Pemrograman Berorientasi Objek", "Denny Alfian, S.Kom., M.Kom", "R.Kelas 3", "MF202320"),
        Jadwal("Kamis", "11:40 - 17:30", "Analisis dan Perancangan Sistem Informasi", "Egga Asoka., S.Si., M.M.S.I.", "R.Kelas 3", "MF202312"),

        // JADWAL HARI JUMAT
        Jadwal("Jumat", "07:00 - 08:40", "Matematika Ekonomi", "M. Arief Rahman, S.E., M.M.", "R.Kelas 3", "MF201320"),
        Jadwal("Jumat", "08:40 - 11:30", "Analisis dan Perancangan Sistem Informasi", "Egga Asoka., S.Si., M.M.S.I.", "R.Kelas 3", "MF202312")
    )
}
