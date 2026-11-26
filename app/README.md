# JFT / JLPT Japanese — Native Android App

Aplikasi Android **native** (bukan web, tanpa WebView) untuk belajar bahasa Jepang:

- **JFT-Basic (bawaan/default):** A2 — Irodori Starter (A1) + Elementary 1 (A2.1) + Elementary 2 (A2.2), lengkap 54 pelajaran, diorganisasikan per Can-do (Going Out, Living, Working) dan 12 deck: Time/Numbers/Counters, Actions, Food, Shopping/Money, Housing/Chores, City/Transport, Body/Medical, Work/Workplace, Procedures/Rules, Weather/Leisure, People/Interaction, Appearance/Degree.
- **JLPT:** N5, N4, N3, N2, N1 — mesin, layar, dan kualitas **sama** dengan JFT. Bedanya hanya kedalaman materi dan jalur bawaan. Tiap level: Vocab, Kanji, Grammar, Reading, Listening. N5 terisi penuh; N4–N1 memakai skema yang sama dan siap diisi lewat Impor JSON (menu Atur) tanpa mengubah kode.

## Teknologi
Kotlin + Jetpack Compose, MVVM, Room (single source of truth, offline-first), DataStore, WorkManager. minSdk 24. Tanpa backend, Firebase, login, atau iklan. UI Bahasa Indonesia; materi Jepang + romaji + Indonesia; mode gelap; teks besar.

## Fitur
Beranda (kemajuan Can-do JFT, SRS jatuh tempo, target 10 menit/hari, streak, tab JLPT), Pelatih Kana, Flashcards, Detail Kanji (arti, on/kun, urutan goresan KanjiVG, radikal, contoh), Kartu Tata Bahasa (pola, rumus, 2 contoh pada materi inti, kesalahan umum), Pemutar Dialog (TTS Android ja-JP, 0.7x/1x), Modul Tempat Kerja JFT, Bacaan & Menyimak JFT, SRS mirip FSRS (Again/Hard/Good/Easy, antrean jatuh tempo, sesi 10/20/50, pengingat harian WorkManager), Kuis (arti kosakata, bacaan kanji, isi kosong tata bahasa, menyimak, kata-gambar via audio) dengan penjelasan instan, Simulasi JFT (60 menit, ±50 soal, 4 bagian, skor /250 lulus 200, analisis Can-do lemah) dan Simulasi JLPT per level (timer, skor per bagian, tata bahasa lemah), Pencarian Room FTS, Impor/Ekspor JSON via SAF, Pengaturan romaji/furigana/TTS.

## Data Seed
JFT: 54 pelajaran Irodori, 1500+ baris kosakata (inti + angka/tanggal/counter/bentuk kata kerja yang sistematis), 300+ baris kanji, 120 pola tata bahasa, 54 dialog + 54 set bacaan + 54 naskah menyimak, 3 varian simulasi JFT penuh. JLPT N5: 800 kosakata, 100 kanji, 80 tata bahasa.
Struktur data kompatibel dengan struktur terbuka JMdict/KANJIDIC2/KanjiVG, urutan tata bahasa ala Tae Kim, topik Irodori. **Ini bukan daftar resmi JLPT/JFT.**

## Build dari HP
Baca **README_PHONE.md** — wajib buat keystore permanen dulu (workflow Generate Keystore), simpan 4 secret, lalu Build Release. Update tanpa uninstall dijamin oleh applicationId tetap `com.musa.jftjapanese`, keystore yang sama, dan versionCode yang selalu naik (100 + GITHUB_RUN_NUMBER).
