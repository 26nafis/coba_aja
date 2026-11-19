# Coba — Daftar Data Dummy

Aplikasi Android sederhana untuk menampilkan daftar data dummy dalam bentuk kartu yang dapat digulir. Proyek ini merupakan aplikasi Compose dasar dan belum memiliki backend Node.js atau database MySQL.

## Tech stack

- **Android**: Kotlin, Jetpack Compose, Material 3
- **Build**: Gradle Kotlin DSL, Android Gradle Plugin
- **Node.js**: belum digunakan pada kondisi proyek saat ini
- **MySQL**: belum digunakan pada kondisi proyek saat ini

## Fitur

- Menampilkan judul halaman “Daftar Data Dummy”
- Menampilkan 10 data contoh
- Menampilkan setiap data dalam kartu berisi judul dan deskripsi
- Daftar dapat digulir menggunakan `LazyColumn`
- Mendukung Android Studio Compose Preview

## Struktur proyek

```text
.
├── app/
│   └── src/
│       ├── androidTest/                 # Pengujian instrumentasi
│       ├── main/
│       │   ├── java/com/example/coba/
│       │   │   ├── MainActivity.kt       # Model, data dummy, dan UI Compose
│       │   │   └── ui/theme/              # Tema Compose
│       │   ├── res/                       # Resource Android
│       │   └── AndroidManifest.xml
│       └── test/                          # Pengujian lokal
├── gradle/
├── app/build.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
└── gradlew / gradlew.bat
```

## Persyaratan

- Android Studio versi yang mendukung Android Gradle Plugin pada proyek
- JDK 11 atau versi yang kompatibel dengan konfigurasi Gradle
- Android SDK dengan compile SDK 37
- Perangkat Android atau emulator dengan minimum API 26

## Cara menjalankan

1. Buka folder proyek ini (`E:/MAGANG`) di Android Studio.
2. Tunggu proses Gradle Sync selesai.
3. Pilih emulator atau perangkat Android yang terhubung.
4. Jalankan konfigurasi `app` melalui tombol **Run**.

Atau gunakan terminal dari folder proyek:

```bash
./gradlew assembleDebug
```

Di Windows:

```bat
gradlew.bat assembleDebug
```

APK debug hasil build berada di `app/build/outputs/apk/debug/`.

## Catatan keamanan

File konfigurasi lokal seperti `local.properties`, folder hasil build, dan file IDE tertentu dikecualikan melalui `.gitignore`. Jangan menyimpan kredensial, token, atau rahasia lain di dalam repositori.
