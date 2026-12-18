# BMI Calculator – Aplikasi Penghitung Indeks Massa Tubuh

## Deskripsi Aplikasi

BMI Calculator merupakan aplikasi Android sederhana yang dibuat untuk memenuhi tugas Ujian Tengah Semester (UTS) mata kuliah Pemrograman Bergerak.

Aplikasi ini digunakan untuk menghitung Body Mass Index (BMI) atau Indeks Massa Tubuh berdasarkan berat badan dan tinggi badan pengguna. Hasil perhitungan akan menampilkan nilai BMI, kategori berat badan, serta deskripsi singkat mengenai hasil tersebut.

Aplikasi ini memiliki dua jenis akses, yaitu **Admin** dan **User**. Keduanya dapat menggunakan kalkulator BMI, tetapi hanya Admin yang memiliki akses untuk melihat riwayat perhitungan BMI.

## Fitur Aplikasi

1. **Splash Screen** – Menampilkan logo aplikasi sebelum masuk ke halaman login.
2. **Login** – Menyediakan akses masuk dengan status Admin dan User.
3. **Dashboard** – Menampilkan halaman utama setelah pengguna berhasil login.
4. **Kalkulator BMI** – Menghitung BMI berdasarkan berat badan (kg) dan tinggi badan (cm).
5. **Kategori BMI** – Menampilkan kategori berat badan berdasarkan hasil perhitungan.
6. **Reset** – Menghapus input dan hasil perhitungan.
7. **Riwayat BMI (Admin)** – Admin dapat melihat seluruh riwayat perhitungan BMI yang tersimpan, termasuk perhitungan yang dilakukan oleh User.
8. **Akses Riwayat Terbatas** – User tidak dapat melihat atau membuka halaman riwayat BMI.
9. **Logout** – Keluar dari akun dan kembali ke halaman login.

## Hak Akses Admin dan User

Aplikasi memiliki pembagian hak akses sebagai berikut:

| Fitur | Admin | User |
|---|---|---|
| Login | ✓ | ✓ |
| Melihat Dashboard | ✓ | ✓ |
| Menggunakan Kalkulator BMI | ✓ | ✓ |
| Melihat Hasil BMI | ✓ | ✓ |
| Reset Perhitungan | ✓ | ✓ |
| Melihat Riwayat BMI | ✓ | ✗ |
| Logout | ✓ | ✓ |

**Catatan:** Riwayat perhitungan disimpan secara lokal menggunakan SharedPreferences dalam format JSON. Data riwayat dapat dilihat oleh Admin melalui menu Riwayat BMI. User tidak mendapatkan akses ke menu tersebut.

## Akun Login Demo

| Status | Username | Password |
|---|---|---|
| Admin | admin | admin123 |
| User | user | user123 |

## Kategori BMI

Aplikasi menggunakan kategori BMI umum untuk orang dewasa:

| Nilai BMI | Kategori |
|---|---|
| Di bawah 18,5 | Berat Badan Kurang |
| 18,5 – 24,9 | Berat Badan Normal |
| 25,0 – 29,9 | Berat Badan Berlebih |
| 30,0 atau lebih | Obesitas |

## Teknologi yang Digunakan

- Android Studio
- Bahasa pemrograman Kotlin
- XML untuk desain antarmuka
- Gradle untuk konfigurasi dan build aplikasi
- SharedPreferences untuk penyimpanan riwayat BMI secara lokal
- JSON untuk pengelolaan data riwayat
- Git dan GitHub untuk pengelolaan source code

## Struktur Project

```text
BMI-Calculator-UTS/
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/bmicalculatoruts/
│           │       ├── SplashActivity.kt
│           │       ├── LoginActivity.kt
│           │       ├── DashboardActivity.kt
│           │       ├── BMICalculatorActivity.kt
│           │       └── HistoryActivity.kt
│           ├── res/
│           │   ├── drawable/
│           │   ├── layout/
│           │   │   ├── activity_main.xml
│           │   │   ├── activity_login.xml
│           │   │   ├── activity_dashboard.xml
│           │   │   ├── activity_bmi.xml
│           │   │   └── activity_history.xml
│           │   └── values/
│           └── AndroidManifest.xml
├── gradle/
├── build.gradle.kts
└── settings.gradle.kts
```

## Rumus Perhitungan BMI

BMI dihitung menggunakan rumus:

**BMI = Berat Badan (kg) / Tinggi Badan (m)²**

Contoh:
- Berat badan: 60 kg
- Tinggi badan: 165 cm atau 1,65 m
- Hasil BMI: 22,0
- Kategori: Berat Badan Normal

## Penyimpanan dan Riwayat BMI

Setiap perhitungan BMI yang berhasil akan disimpan secara otomatis menggunakan SharedPreferences.

Data yang disimpan meliputi:
- Username pengguna.
- Berat badan.
- Tinggi badan.
- Nilai BMI.
- Kategori berat badan.

Riwayat ditampilkan berdasarkan perhitungan terbaru terlebih dahulu. Admin dapat membuka menu **Riwayat BMI** melalui Dashboard untuk melihat seluruh data perhitungan yang tersimpan pada perangkat.

Sementara itu, User hanya dapat melakukan perhitungan BMI dan melihat hasil perhitungannya sendiri tanpa memiliki akses ke halaman riwayat.

**Catatan:** Penyimpanan riwayat masih menggunakan penyimpanan lokal pada perangkat, bukan database online.

## Cara Menjalankan Aplikasi

1. Clone repository ini ke komputer.
2. Buka project menggunakan Android Studio.
3. Tunggu proses Gradle Sync selesai.
4. Jalankan aplikasi menggunakan emulator atau perangkat Android.
5. Login menggunakan akun Admin atau User.
6. Gunakan fitur kalkulator BMI untuk melakukan perhitungan.
7. Login sebagai Admin untuk melihat riwayat perhitungan melalui menu Riwayat BMI.

## Repository

Source code aplikasi tersedia di GitHub:

https://github.com/Dvanaz/BMI-Calculator-UTS

## Tujuan Pembuatan

Aplikasi ini dibuat sebagai salah satu penerapan pembelajaran Pemrograman Bergerak, khususnya penggunaan Kotlin, XML, Activity, Intent, komponen antarmuka, pengolahan data input dan output, serta penyimpanan data sederhana pada aplikasi Android.

---

**Dibuat untuk memenuhi tugas Ujian Tengah Semester (UTS) – Pemrograman Bergerak.**
