# 📱 Praktikum 8 — Menggunakan Multimedia (Jetpack Compose)

Praktikum ini membahas **pengembangan aplikasi Android berbasis multimedia** menggunakan **Jetpack Compose**. Fokus utama **Praktikum 8** adalah implementasi **pengelolaan media gambar, audio, dan video**, meliputi **Camera & Gallery**, **Audio Recorder**, **Audio Player**, serta **Video Player** dengan dukungan **gesture interaktif** dan **manajemen file multimedia** secara aman.

Aplikasi **Multimedia** dikembangkan sebagai aplikasi pembelajaran yang mendemonstrasikan **preview media langsung di dalam screen**, **pinch zoom & pan gesture**, **pemutaran audio–video berbasis ExoPlayer**, serta **penyimpanan media menggunakan MediaStore (Scoped Storage)**. Seluruh fitur dirancang responsif terhadap perubahan orientasi layar untuk memastikan pengalaman pengguna yang stabil dan user-friendly.

**Topik:** Multimedia Android, Camera & Gallery, Audio Recorder, Audio Player, Video Player, Gesture (Zoom & Pan), ExoPlayer, MediaStore, Jetpack Compose

---

## 🧑‍🎓 Informasi Mahasiswa

| Informasi         | Data                                                        |
| ----------------- | ----------------------------------------------------------- |
| Mata Kuliah       | Pemrograman Mobile                                          |
| Dosen Pengampu    | Muhayat, M.IT                                               |
| Praktikum         | P8 – Menggunakan Multimedia                                 |
| Nama Mahasiswa    | Husna Norgina                                               |
| NIM               | 230104040056                                                |
| Kelas             | TI23B                                                       |
| Repo GitHub       | https://github.com/husna-norgina/p8_multimedia_230104040056 |
| Tanggal Praktikum | 17-12-2025                                                  |

---

## 🎯 Tujuan Praktikum

1. Memahami konsep pengelolaan multimedia (gambar, audio, dan video) pada aplikasi Android.
2. Mengimplementasikan **Camera & Gallery** menggunakan Jetpack Compose.
3. Menampilkan preview media langsung di dalam screen tanpa berpindah halaman.
4. Menerapkan **gesture interaktif** berupa *pinch zoom* dan *pan/geser*.
5. Menangani perubahan orientasi layar tanpa kehilangan state media.
6. Menyimpan foto hasil kamera secara permanen ke galeri perangkat.
7. Mengembangkan **Audio Recorder** dan **Audio Player**.
8. Mengimplementasikan **Video Player berbasis ExoPlayer**.
9. Mengelola file multimedia (list, rename, delete) secara aman.

---

## 🛠 Tools & Environment

* Android Studio (2025)
* Android SDK (minSdk 24)
* Kotlin
* Jetpack Compose
* Material Design 3 (MD3)
* ExoPlayer (AndroidX Media3)
* Android Emulator / Real Device
* Git & GitHub

---

## 🧱 Struktur Aplikasi

Aplikasi dikembangkan menggunakan **Jetpack Compose** dengan pembagian struktur aplikasi sebagai berikut:

* **HomeScreen.kt** — Halaman utama aplikasi yang menampilkan menu navigasi fitur multimedia.
* **CameraGalleryScreen.kt** — Fitur Camera & Gallery untuk mengambil foto, memilih media dari galeri, serta menampilkan preview media dengan dukungan gesture zoom dan geser.
* **AudioRecorderScreen.kt** — Fitur perekaman audio menggunakan MediaRecorder.
* **AudioPlayerScreen.kt** — Fitur pemutaran audio yang menampilkan daftar rekaman, kontrol play/pause, slider durasi, serta manajemen file audio (rename dan delete).
* **VideoPlayerScreen.kt** — Fitur pemutaran video berbasis ExoPlayer dengan dukungan fullscreen dan kontrol playback.
* **NavGraph.kt** — Pengaturan navigasi antar screen aplikasi.
* **Screens.kt** — Definisi route dan screen yang digunakan dalam navigasi aplikasi.
* **FileManagerUtility.kt** — Utilitas untuk pengelolaan file multimedia secara aman.
* **VideoFileData.kt** — Model data untuk merepresentasikan file video.
* **Theme.kt** — Konfigurasi utama Material Design 3 pada aplikasi.
* **Color.kt** — Pengaturan skema warna aplikasi.
* **Shape.kt** — Pengaturan bentuk komponen UI.
* **Type.kt** — Pengaturan tipografi aplikasi.
* **MainActivity.kt** — Entry point utama aplikasi.

---

## 🧩 Implementasi Praktikum

### 🔹 Camera & Gallery

Pengambilan foto dan pemilihan media dari galeri dengan preview langsung, dukungan zoom & geser, serta penyimpanan permanen ke galeri menggunakan MediaStore.

### 🔹 Audio Recorder & Audio Player

Rekaman audio menggunakan MediaRecorder, pemutaran audio dengan kontrol play/pause, slider durasi, serta fitur rename dan delete file audio.

### 🔹 Video Player

Pemutaran video menggunakan ExoPlayer dengan dukungan fullscreen, zoom, pan, dan manajemen file video.

### 🔹 Gesture & Responsivitas

Gesture pinch zoom dan pan diterapkan pada image dan video, serta aplikasi tetap stabil saat rotasi layar (portrait & landscape).

---

## 📸 Screenshot Praktikum

Berikut merupakan hasil implementasi aplikasi **Multimedia** pada **Praktikum 8 – Menggunakan Multimedia**:

**Gambar 1.** HomeScreen
![Home](evidence/1.%20HomeScreen.jpg)

**Gambar 2.** CameraGalleryScreen
![Camera Gallery](evidence/2.%20CameraGalleryScreen.jpg)

**Gambar 3.** OpenCameraScreen
![Open Camera](evidence/3.%20OpenCameraScreen.jpg)

**Gambar 4.** PhotoSavedScreen
![Photo Saved](evidence/4.%20PhotoSavedScreen.jpg)

**Gambar 5.** AudioRecorderScreen
![Audio Recorder](evidence/5.%20AudioRecorderScreen.jpg)

**Gambar 6.** StartRecordingScreen
![Start Recording](evidence/6.%20StartRecordingScreen.jpg)

**Gambar 7.** RenameAudioScreen
![Rename Audio](evidence/7.%20RenameAudioScreen.jpg)

**Gambar 8.** DeleteAudioScreen
![Delete Audio](evidence/8.%20DeleteAudioScreen.jpg)

**Gambar 9.** AudioPlayerScreen
![Audio Player](evidence/9.%20AudioPlayerScreen.jpg)

**Gambar 10.** VideoUnavailableScreen
![Video Unavailable](evidence/10.%20VideoUnavailableScreen.jpg)

**Gambar 11.** VideoPlayerScreen
![Video Player](evidence/11.%20VideoPlayerScreen.jpg)

**Gambar 12.** RenameVideoScreen
![Rename Video](evidence/12.%20RenameVideoScreen.jpg)

**Gambar 13.** DeleteVideoScreen
![Delete Video](evidence/13.%20DeleteVideoScreen.jpg)

---

## 📄 Laporan Praktikum

[230104040056_Husna Norgina_P8.pdf](evidence/230104040056_Husna%20Norgina_P8.pdf)

> Semua screenshot dan laporan praktikum disimpan pada folder:  
> 📂 `./evidence/`

---

## 📊 Analisis Praktikum

* Fitur multimedia berhasil diimplementasikan sesuai modul.
* Gesture zoom & pan berjalan dengan baik.
* Audio dan video dapat diputar tanpa crash.
* File multimedia dapat dikelola dengan aman.
* UI responsif pada mode portrait dan landscape.

---

## ✅ Kesimpulan

Berdasarkan hasil **Praktikum 8 – Menggunakan Multimedia**, dapat disimpulkan bahwa integrasi Camera & Gallery, Audio Recorder, Audio Player, serta Video Player berbasis ExoPlayer yang dikembangkan menggunakan **Jetpack Compose** mampu menghasilkan aplikasi Android multimedia yang **modern, interaktif, stabil, dan user-friendly** sesuai praktik pengembangan Android modern.

---

📝 *Disusun oleh Husna Norgina (230104040056) — Praktikum 8 Pemrograman Mobile*
