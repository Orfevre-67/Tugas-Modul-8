# Tugas Modul 8 - Sistem Nilai Mahasiswa (JavaFX)

Aplikasi desktop (GUI) sederhana untuk mengelola nilai mahasiswa, dibuat dengan **Java** dan **JavaFX** sebagai tugas Praktikum Pemrograman Dasar Modul 8 (GUI Programming).

**Kelompok 47**

| No |              Nama                |      NIM       |
|----|----------------------------------|----------------|
| 1  | Leo Jala Pratama                 | 21120126130069 |
| 2  | Muhammad Revo Hadi Riskiono      | 21120126130059 |
| 3  | Nicolay Aprilio Hutabarat        | 21120126140116 |
| 4  | Mohammad Darrel Radhitya Afadtra | 21120126140182 |

---

## Tampilan Aplikasi

> Ganti baris di bawah dengan screenshot aplikasimu.
> Unggah gambarnya ke repo (misalnya folder `docs/`), lalu tulis: `![Tampilan Aplikasi](docs/tampilan.png)`

---

## Fitur

- Menambah data mahasiswa (nama, NIM, 3 nilai tugas, UTS, UAS).
- Memilih jenis mahasiswa: **Reguler** atau **Beasiswa** (bonus +5 nilai akhir).
- Menampilkan data di tabel beserta **nilai akhir** dan **grade**.
- Mencari mahasiswa berdasarkan **NIM**.
- Melihat detail mahasiswa dengan mengklik baris tabel.
- Statistik otomatis: jumlah mahasiswa, rata-rata kelas, dan nilai tertinggi.
- Validasi input: kolom kosong, nilai bukan angka, nilai di luar 0-100, NIM bukan angka, dan NIM kembar akan memunculkan pesan error.
- Watermark "Kelompok 47" pada tampilan aplikasi.

## Rumus Penilaian

| Jenis | Rumus Nilai Akhir |
|-------|-------------------|
| Reguler | 30% rata-rata tugas + 30% UTS + 40% UAS |
| Beasiswa | Sama seperti Reguler, ditambah bonus 5 (maksimal 100) |

| Nilai Akhir | Grade |
|-------------|-------|
| >= 85 | A |
| >= 70 | B |
| >= 55 | C |
| >= 40 | D |
| < 40 | E |

## Materi Modul yang Digunakan

| Modul | Materi | Penerapan di program |
|-------|--------|----------------------|
| Modul 1 | Variabel, tipe data, array | `double[] nilaiTugas`, `TextField[] inputTugas` |
| Modul 2 | Pengkondisian | `if-else` pada penentuan grade dan validasi input |
| Modul 3 | Perulangan | `for` (rata-rata tugas, pembuatan input), `while` (pencarian NIM) |
| Modul 4 | Function / method | Method `void` dan method return seperti `ambilNilai()` dan `buatInput()` |
| Modul 5 | OOP I | Class, object, constructor, inheritance (`extends`, `super`) |
| Modul 6 | OOP II | Abstract class, encapsulation, getter/setter, polymorphism |
| Modul 8 | GUI Programming | `Stage`, `Scene`, `VBox`, `HBox`, `GridPane`, event handling `setOnAction`, CSS |

## Struktur Project

```
Tugas-Modul-8/
├── pom.xml
├── .gitignore
├── README.md
└── src/main/java/org/example/
    ├── Main.java                (GUI JavaFX + logika aplikasi)
    ├── Mahasiswa.java           (abstract class induk)
    ├── MahasiswaReguler.java    (subclass: rumus nilai reguler)
    └── MahasiswaBeasiswa.java   (subclass: rumus nilai beasiswa + bonus)
```

## Teknologi

- Java (JDK 24)
- JavaFX 24.0.2 (`javafx-controls`)
- Maven (dengan `javafx-maven-plugin` 0.0.8)
- IDE: IntelliJ IDEA

---

## Langkah Pengerjaan

1. **Buat project Maven baru** di IntelliJ IDEA: *File -> New Project*, pilih **Java**, build system **Maven**, JDK **24**, lalu beri nama project.
2. **Ganti isi `pom.xml`** dengan konfigurasi JavaFX (dependency `javafx-controls` versi 24.0.2 dan `javafx-maven-plugin` dengan `mainClass` = `org.example.Main`). Setelah itu klik **Reload All Maven Projects** dan tunggu dependency selesai diunduh.
3. **Buat package `org.example`** di dalam `src/main/java`.
4. **Buat abstract class `Mahasiswa`**. Isinya atribut (`nama`, `nim`, `nilaiTugas`, `uts`, `uas`), constructor, getter/setter, method `rataRataTugas()`, method `tentukanGrade()`, serta method abstrak `hitungNilaiAkhir()` dan `getJenis()`.
5. **Buat subclass `MahasiswaReguler` dan `MahasiswaBeasiswa`** yang mewarisi `Mahasiswa`, lalu meng-override `hitungNilaiAkhir()` dengan rumus masing-masing (polymorphism).
6. **Buat class `Main`** yang mewarisi `Application` dan meng-override method `start(Stage stage)`:
   - Susun form input memakai `GridPane` (`Label`, `TextField`, `RadioButton`).
   - Buat tombol *Tambah Mahasiswa*, *Hapus Semua*, dan *Cari*, lalu pasang event handler dengan `setOnAction`.
   - Buat `TableView` untuk menampilkan data dari `ObservableList`.
   - Gabungkan semua komponen dengan `VBox` dan `HBox`, tambahkan gradient latar belakang lewat CSS (`setStyle`).
   - Tambahkan watermark "Kelompok 47" memakai `StackPane`.
7. **Tambahkan validasi input** di method `ambilNilai()` dan `tambahMahasiswa()`, dengan pesan error ditampilkan lewat `Alert`.
8. **Jalankan aplikasi** (lihat bagian di bawah) dan uji semua fitur.
9. **Upload ke GitHub** dari folder paling luar project (yang berisi `pom.xml`). Folder `.idea` dan `target` diabaikan lewat `.gitignore`.

## Cara Menjalankan

### Lewat IntelliJ IDEA

1. Clone repository ini, lalu buka foldernya di IntelliJ IDEA (**File -> Open**, pilih folder yang berisi `pom.xml`).
2. Tunggu Maven selesai mengunduh dependency. Kalau belum otomatis, klik **Reload All Maven Projects** di panel Maven.
3. Buka panel **Maven** di sisi kanan, lalu pilih **Plugins -> javafx -> javafx:run** dengan klik dua kali.

> Tombol Run (ikon segitiga hijau) biasa tidak dipakai karena JavaFX dijalankan lewat plugin Maven.

### Lewat Terminal (jika Maven sudah terpasang)

```
git clone https://github.com/Orfevre-67/Tugas-Modul-8.git
cd Tugas-Modul-8
mvn javafx:run
```

Pastikan JDK yang dipakai versi 24 atau lebih baru.

## Contoh Penggunaan

1. Isi nama, NIM, nilai tugas 1-3, UTS, dan UAS, lalu pilih jenis mahasiswa.
2. Klik **Tambah Mahasiswa**. Data muncul di tabel beserta nilai akhir dan grade.
3. Klik baris di tabel atau gunakan kolom **Cari** untuk melihat detail mahasiswa.
4. Klik **Hapus Semua** untuk mengosongkan seluruh data.

**Contoh perhitungan:** Budi (Reguler) dengan tugas 80, 90, 70, UTS 85, dan UAS 90 memperoleh rata-rata tugas 80, sehingga nilai akhirnya `0,3 x 80 + 0,3 x 85 + 0,4 x 90 = 85,50` dengan grade **A**.

---

*Dibuat oleh Kelompok 47 - Praktikum Pemrograman Dasar.*
