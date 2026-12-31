# Muse AI — Multi-Account Switcher (Android)

Aplikasi Android ringan buatan **Sketchware Pro** untuk login dan gonta-ganti banyak akun **Meta Muse (`muse.ai`)** dalam satu aplikasi. Dibangun 100% dengan Java & WebView bawaan Android tanpa library eksternal (`androidx.webkit` / `Glide`).

- **Repository:** https://github.com/eruuamamiya/muse-ai-manage-account
- **Download APK (v1.0.0):** https://github.com/eruuamamiya/muse-ai-manage-account/releases

## Fitur Utama

- **Multi-Akun Login (Email + OTP / Password)** — `LoginActivity` otomatis mendeteksi layar email , OTP & Password (`muse.ai`) sehingga halaman tidak menutup sebelum masuk ke menu chat AI.
- **Dukungan Verifikasi Video Selfie (Login)** — `LoginActivity` dilengkapi izin **Kamera & Mikrofon** (`onPermissionRequest` + `onRequestPermissionsResult`) agar verifikasi video selfie Meta berjalan normal saat login.
- **Auto-Capture Cookie & Swap Akun** — Cookie otomatis tersimpan ke `SharedPreferences` setelah login. Saat membuka akun dari `GridView`, cookie lama dibersihkan via callback (`removeAllCookies`) sebelum cookie akun terpilih dipasang dan dimuat ke `https://muse.ai`.
- **Upload File & Voice Mic (Chat)** — `ChatActivity` mendukung upload file (single & multi-file via `ACTION_GET_CONTENT`) dan izin mikrofon (`RECORD_AUDIO`) untuk input suara, tanpa meminta izin kamera di layar chat.
- **Avatar Bulat Otomatis** — Mengambil foto profil acak dari `https://api.waifu.best/images`, dipotong bulat halus dengan `BitmapShader` + cache RAM langsung di Java murni.
- **Dialog Kasih Nama & Tambah Akun (Dark UI)** — Popup gelap rounded (`#1F1F1F` / `#2B2B2B`) dengan aksen biru untuk menu **`+ Akun`** dan **Kasih Nama Akun** lengkap dengan preview avatar bulat.
- **GridView Dashboard 2 Kolom** — Menampilkan daftar akun tersimpan (`name`, `status`, dan avatar bulat) dengan font `ggmono.ttf`.
- **Proteksi Tombol Back di Chat** — Di `ChatActivity`, tombol Back HP hanya mengontrol riwayat WebView dan tidak langsung keluar ke `MainActivity`. Kembali ke daftar akun hanya lewat ikon **`m`** di pojok kiri atas toolbar.

## Struktur Proyek

```text
.
├── AndroidManifest.xml
├── README.md
├── assets/fonts/ggmono.ttf
├── java/co/id/eruu/museai/
│   ├── MainActivity.java        # GridView akun, popup + Akun, dialog dark kasih nama & loader avatar
│   ├── LoginActivity.java       # WebView login email+OTP, izin kamera/mic selfie, capture cookie & avatar API
│   ├── ChatActivity.java        # WebView muse.ai, cookie swap, upload file, mic & kunci tombol Back
│   ├── DebugActivity.java
│   ├── FileUtil.java
│   ├── SketchApplication.java
│   └── SketchwareUtil.java
└── res/
    ├── drawable-xhdpi/          # app_icon.png, muse_logo.png, ic_home_white.png, default_image.png
    ├── layout/                  # main.xml, login.xml, chat.xml, account_item.xml
    └── values/                  # colors.xml, strings.xml, styles.xml
