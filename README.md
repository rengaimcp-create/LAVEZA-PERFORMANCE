# FF PERFORMANCE TOOLS V2.0 — Android Native

Project Android native menggunakan Kotlin + Jetpack Compose. Bukan HTML wrapper.

## Fitur yang benar-benar diimplementasikan
- Dashboard Android native.
- Slider Sensitivity X, Sensitivity Y, Drag Precision (1–100).
- Preset LOW, NORMAL, BALANCED, ULTRA, ULTRA HARD.
- Preview dan copy preset ke clipboard.
- Informasi model perangkat dan versi Android.
- Membaca refresh rate saat ini dan mode layar yang dilaporkan Android.
- Meminta preferred display mode tertinggi yang dilaporkan tersedia untuk window aplikasi.
- Shortcut ke Display Settings dan Battery Saver Settings.

## Batasan penting
- Pemilihan preferred display mode adalah permintaan untuk window aplikasi ini, bukan jaminan mengubah refresh rate seluruh sistem atau game.
- Android/OEM dapat mengabaikan atau membatasi permintaan berdasarkan perangkat, suhu, daya, dan kebijakan sistem.
- Aplikasi biasa tidak dapat mengubah touch sampling rate tersembunyi, mempercepat hardware touchscreen, atau memaksa Free Fire menerima input lebih cepat.
- Tidak ada root, Shizuku, injeksi, auto-aim, atau modifikasi file game di versi ini.
- Slider sensitivitas merupakan preset/rekomendasi yang disalin untuk diterapkan manual; bukan kontrol sensitivitas internal Free Fire.

## Build APK
1. Ekstrak folder ZIP.
2. Buka folder `FF_PERFORMANCE_TOOLS_ANDROID` melalui Android Studio.
3. Gunakan JDK 17 dan Android SDK Platform 35.
4. Tunggu Gradle Sync.
5. Pilih Build > Build Bundle(s) / APK(s) > Build APK(s).
6. APK debug biasanya muncul di `app/build/outputs/apk/debug/app-debug.apk`.

## Catatan build
Source project disiapkan, tetapi APK belum dikompilasi atau diuji pada perangkat dalam sesi pembuatan ini.

## Catatan optimasi produksi
- UI memakai Compose state lokal dan tidak menjalankan polling background.
- Pembacaan display hanya dilakukan saat layar dibuka atau tombol ditekan.
- Tidak ada network permission atau dependency runtime yang tidak diperlukan.
- Untuk rilis produksi, aktifkan R8/minification, buat signing config release yang aman, uji pada beberapa OEM/refresh-rate, dan ukur startup/jank sebelum menambah optimasi.
