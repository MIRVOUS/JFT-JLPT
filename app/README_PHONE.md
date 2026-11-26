# Build & Update dari HP (Tanpa Desktop) - JFT / JLPT Japanese App

> Baca ini dulu sebelum install pertama kali. Kalau langkah keystore dilewati, update nanti WAJIB uninstall.

## 0. Syarat Update Tanpa Uninstall

Update tanpa uninstall HANYA bisa kalau 3 hal ini selalu sama:

1.  **Package / applicationId sama:** jangan pernah ganti. Contoh yang dipakai project ini: `com.musa.jftjapanese`
2.  **Keystore / kunci signing SAMA:** semua build release harus ditandatangani dengan 1 keystore yang sama, yang disimpan di GitHub Secrets.
3.  **versionCode SELALU NAIK:** workflow otomatis menaikkan `versionCode` dari `GITHUB_RUN_NUMBER`. Jangan pernah menurunkan angka ini secara manual.

> JANGAN install APK pertama yang dibuat sebelum keystore permanen jadi. APK yang dibuat dengan key debug sementara tidak bisa di-update, harus uninstall dulu.

## 1. Persiapan Sekali Saja: Buat Keystore Permanen (Wajib, dari HP)

Lakukan ini SATU KALI sebelum install pertama.

### 1.1. Buat password dan simpan

Buat 3 nilai ini dan simpan di catatan HP (jangan sampai hilang):

* `KEYSTORE_PASSWORD`: contoh `Jft2026!Aman`
* `KEY_PASSWORD`: boleh sama dengan di atas supaya gampang
* `KEY_ALIAS`: contoh `release`

Kalau 3 nilai ini hilang, kamu tidak bisa lagi update tanpa uninstall.

### 1.2. Jalankan workflow Generate Keystore

1.  Buka repo di browser HP (Chrome), pakai mode Desktop kalau perlu.
2.  Tab **Actions**.
3.  Pilih workflow **Generate Keystore**.
4.  Tap **Run workflow**, isi `KEY_ALIAS`, `KEYSTORE_PASSWORD`, `KEY_PASSWORD` dengan nilai dari langkah 1.1.
5.  Tunggu sampai hijau.

### 1.3. Ambil hasil keystore

1.  Di halaman run yang sudah hijau, scroll ke bawah ke **Artifacts**.
2.  Download `keystore-b64.txt`.
3.  Buka file itu di HP, copy SELURUH isinya (teks Base64 yang panjang, satu baris).

### 1.4. Simpan sebagai Secrets

1.  Di repo, buka **Settings > Secrets and variables > Actions**.
2.  Tap **New repository secret**, buat 4 secret ini satu per satu:

| Nama Secret | Isi |
| :--- | :--- |
| `ANDROID_KEYSTORE_BASE64` | Paste seluruh isi `keystore-b64.txt` |
| `KEYSTORE_PASSWORD` | Password dari langkah 1.1 |
| `KEY_ALIAS` | Alias dari langkah 1.1 |
| `KEY_PASSWORD` | Password key dari langkah 1.1 |

3.  Setelah 4 secret tersimpan, hapus artifact `keystore-b64.txt` di halaman Actions (supaya file kunci tidak tersimpan lama).
4.  Hapus juga file download `keystore-b64.txt` di HP.

Mulai dari sini, SEMUA build release akan memakai keystore yang sama. Inilah yang membuat update tanpa uninstall bisa jalan.

## 2. Build Release (Setiap Ada Perubahan Kode)

1.  Edit kode dari HP lewat github.com (tap file > pensil > Commit changes). Atau terima hasil edit dari muse.ai lalu push ke repo.
2.  Buka **Actions > Build Release**.
3.  Tap **Run workflow** (atau biarkan auto-run saat push ke `main`).
4.  Tunggu sampai hijau. Workflow HANYA menjalankan `./gradlew assembleRelease`. Tidak ada `assembleDebug`.
5.  Scroll ke bawah ke **Artifacts**, download `app-release.apk`.

> Jangan download APK dari tempat lain. Selalu dari Artifacts build terbaru supaya `versionCode`-nya paling baru.

## 3. Install Pertama Kali

1.  Buka file `app-release.apk` di HP.
2.  Izinkan **Install dari sumber tidak dikenal** kalau diminta.
3.  Tap **Install**.
4.  Buka aplikasi, pilih track **JFT-Basic** (default).

## 4. Update Tanpa Uninstall (Kalau Ada Perubahan Kode Lagi)

1.  Pastikan 4 secret di langkah 1.4 masih ada dan tidak diubah.
2.  Build lagi seperti langkah 2. Pastikan run-nya hijau.
3.  Download `app-release.apk` yang BARU (cek tanggalnya paling baru).
4.  Buka file APK itu langsung. HP akan menampilkan **Update**, bukan **Install baru**.
5.  Tap **Update**. Data belajar, SRS, dan progres TIDAK hilang karena package dan signing sama, dan database Room di-migrate (tidak dihapus).

> Jangan uninstall dulu. Kalau kamu uninstall, data lokal hilang.

## 5. Troubleshooting

| Gejala | Penyebab & Solusi |
| :--- | :--- |
| `App not installed` / `Signature mismatch` | Keystore berubah. Kamu install APK dari keystore lain. Solusi: build ulang dengan secret keystore yang benar (langkah 1.4). Jangan ganti secret. |
| `Downgrade` / `Version lama` | Kamu install APK lama di atas APK baru. Solusi: download Artifact terbaru, cek tanggal run-nya. |
| Tombol Update tidak muncul, malah Install baru | `applicationId` berubah. Solusi: jangan pernah ganti `applicationId` di `build.gradle.kts`. Harus tetap `com.musa.jftjapanese`. |
| Data hilang setelah update | Kamu uninstall dulu. Solusi: update langsung timpa, jangan uninstall. Untuk jaga-jaga, rutin Export JSON dari menu Settings di aplikasi. |
| Build gagal di Actions | Buka log Actions, copy log error-nya, kirim ke muse.ai. Jangan ubah secret. |

## 6. Checklist Sebelum Paste Prompt ke muse.ai

Pastikan prompt yang kamu paste sudah berisi 3 hal ini:

* [ ] Workflow HANYA `assembleRelease`, bukan `assembleDebug`.
* [ ] Ada workflow `Generate Keystore` sekali saja.
* [ ] `applicationId` dikunci, `versionCode` naik otomatis dari `GITHUB_RUN_NUMBER`, dan signing baca dari 4 secret di atas.

Kalau 3 ini tidak ada, update tanpa uninstall tidak terjamin.

## 7. Keamanan

* Jangan pernah commit file `.jks` / `.keystore` ke repo.
* Jangan pernah kirim isi `ANDROID_KEYSTORE_BASE64` ke orang lain atau ke chat publik.
* Kalau secret bocor, ganti keystore = semua user lama harus uninstall sekali, lalu pakai keystore baru seterusnya.
