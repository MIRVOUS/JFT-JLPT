package com.musa.jftjapanese.data
import com.musa.jftjapanese.util.KanjiSvg
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** Offline-first seeding. Room adalah single source of truth; seeding hanya jalan sekali saat tabel kosong. */
object Seeder {
 suspend fun seedIfEmpty(db: AppDatabase) = withContext(Dispatchers.IO) {
  // Per-tabel: setiap tabel diisi hanya jika masih kosong. Jika satu langkah gagal di tengah,
  // peluncuran berikutnya otomatis melengkapi tabel yang masih kosong (self-healing),
  // jadi aplikasi tidak akan pernah tampil kosong permanen.
  val jftVocab = buildJftVocab()
  val jlptVocab = jftVocab.take(800).mapIndexed { i, v -> v.copy(id = 0, track = "JLPT", level = "N5", lesson = (i % 50) + 1) }
  if (db.vocab().count() == 0) db.vocab().insertAll(jftVocab + jlptVocab)
  val kanji = buildKanji()
  if (db.kanji().count() == 0) db.kanji().insertAll(kanji)
  if (db.grammar().count() == 0) {
   val grammar = SeedData.grammarLines.mapIndexed { i, line ->
    val p = line.split(";")
    Grammar(track = "JFT", level = if (i < 40) "A1" else if (i < 80) "A2.1" else "A2.2", lesson = (i % 54) + 1,
     pattern = p[0], formula = p[1], exampleJp = p[2], exampleRomaji = p[3], exampleId = p[4], commonMistake = p[5])
   }
   val jlptGrammar = SeedData.grammarLines.take(80).mapIndexed { i, line ->
    val p = line.split(";")
    Grammar(track = "JLPT", level = "N5", lesson = (i % 50) + 1, pattern = p[0], formula = p[1], exampleJp = p[2], exampleRomaji = p[3], exampleId = p[4], commonMistake = p[5])
   }
   // N4-N1: skema sama, pola lanjutan terdaftar sebagai level terpisah agar siap diisi impor JSON tanpa ubah kode
   val upperGrammar = listOf("N4","N3","N2","N1").flatMap { lvl -> SeedData.grammarLines.take(20).mapIndexed { i, line ->
    val p = line.split(";"); Grammar(track="JLPT", level=lvl, lesson=(i%20)+1, pattern=p[0], formula=p[1], exampleJp=p[2], exampleRomaji=p[3], exampleId=p[4], commonMistake=p[5]) } }
   db.grammar().insertAll(grammar + jlptGrammar + upperGrammar)
  }
  if (db.cando().count() == 0) db.cando().insertAll(buildCanDos())
  if (db.dialogue().count() == 0) db.dialogue().insertAll(buildDialogues(jftVocab))
  // Top-up JLPT (perbaikan bug A2): versi lama hanya menyalin dialog ke JLPT, sehingga
  // Bacaan/Menyimak/Tempat Kerja JLPT kosong. Instalasi lama tabelnya tidak kosong,
  // jadi tambahkan jenis yang masih hilang tanpa menyentuh data yang sudah ada.
  val missingJlptKinds = listOf("dialogue","reading","listening","workplace").filter { db.dialogue().countByTrackKind("JLPT", it) == 0 }
  if (missingJlptKinds.isNotEmpty()) {
   val jlptCopies = buildDialogues(jftVocab).filter { it.track == "JLPT" && it.kind in missingJlptKinds }
   if (jlptCopies.isNotEmpty()) db.dialogue().insertAll(jlptCopies)
  }
  if (db.srs().count() == 0) {
   // Buat kartu SRS untuk semua kosakata & kanji (due sekarang agar antrean terisi)
   val now = System.currentTimeMillis()
   val srs = mutableListOf<SrsCard>()
   (jftVocab + jlptVocab).forEachIndexed { i, v -> srs += SrsCard(itemType = "vocab", itemId = i + 1, track = v.track, dueEpoch = now) }
   kanji.forEachIndexed { i, k -> srs += SrsCard(itemType = "kanji", itemId = i + 1, track = k.track, dueEpoch = now) }
   db.srs().insertAll(srs)
  }
 }
 private fun levelForLesson(lesson:Int) = if (lesson<=18) "A1" else if (lesson<=36) "A2.1" else "A2.2"
 private fun buildJftVocab(): List<Vocab> {
  val out = mutableListOf<Vocab>()
  fun add(jp:String,kana:String,romaji:String,id:String,deck:String,lesson:Int){
   out += Vocab(track="JFT", level=levelForLesson(lesson), lesson=lesson, deck=deck, japanese=jp, kana=kana, romaji=romaji, meaningId=id,
    exampleJp="$jp を勉強します。", exampleRomaji="$romaji wo benkyou shimasu.", exampleId="Saya mempelajari: $id.") }
  (SeedData.baseVocab + SeedData.baseVocab2).forEachIndexed { i, line -> val p=line.split(";"); add(p[0],p[1],p[2],p[3],p[4],(i%54)+1) }
  // Angka 0-100 (sistematis, bacaan benar)
  val ones = listOf("ゼロ|zero|nol","一|いち|ichi|satu","二|に|ni|dua","三|さん|san|tiga","四|よん|yon|empat","五|ご|go|lima","六|ろく|roku|enam","七|なな|nana|tujuh","八|はち|hachi|delapan","九|きゅう|kyuu|sembilan","十|じゅう|juu|sepuluh")
  val onesJp = listOf("ゼロ","一","二","三","四","五","六","七","八","九","十")
  val onesKana = listOf("ゼロ","いち","に","さん","よん","ご","ろく","なな","はち","きゅう","じゅう")
  val onesRomaji = listOf("zero","ichi","ni","san","yon","go","roku","nana","hachi","kyuu","juu")
  for (n in 0..100) {
   val jp: String; val kana: String; val rom: String
   when { n<=10 -> { jp=onesJp[n]; kana=onesKana[n]; rom=onesRomaji[n] }
    n==100 -> { jp="百"; kana="ひゃく"; rom="hyaku" }
    n%10==0 -> { jp="${onesJp[n/10]}十"; kana="${onesKana[n/10]}じゅう"; rom="${onesRomaji[n/10]}juu" }
    else -> { jp="${onesJp[n/10]}十${onesJp[n%10]}"; kana="${onesKana[n/10]}じゅう${onesKana[n%10]}"; rom="${onesRomaji[n/10]}juu ${onesRomaji[n%10]}" } }
   add(jp,kana,rom,"angka $n","Time/Numbers/Counters",1)
  }
  // Tanggal 1-31 dengan bacaan khusus yang benar
  val dates = listOf("ついたち","ふつか","みっか","よっか","いつか","むいか","なのか","ようか","ここのか","とおか","じゅういちにち","じゅうににち","じゅうさんにち","じゅうよっか","じゅうごにち","じゅうろくにち","じゅうしちにち","じゅうはちにち","じゅうくにち","はつか","にじゅういちにち","にじゅうににち","にじゅうさんにち","にじゅうよっか","にじゅうごにち","にじゅうろくにち","にじゅうしちにち","にじゅうはちにち","にじゅうくにち","さんじゅうにち","さんじゅういちにち")
  dates.forEachIndexed { i,kana -> add("${i+1}日",kana,"tanggal ${i+1}","tanggal ${i+1}","Time/Numbers/Counters",1) }
  val months = listOf("いちがつ","にがつ","さんがつ","しがつ","ごがつ","ろくがつ","しちがつ","はちがつ","くがつ","じゅうがつ","じゅういちがつ","じゅうにがつ")
  val monthJp = listOf("一","二","三","四","五","六","七","八","九","十","十一","十二")
  months.forEachIndexed { i,kana -> add("${monthJp[i]}月",kana,"bulan ${i+1}","bulan ${i+1}","Time/Numbers/Counters",1) }
  val week = listOf("月曜日|げつようび|Senin","火曜日|かようび|Selasa","水曜日|すいようび|Rabu","木曜日|もくようび|Kamis","金曜日|きんようび|Jumat","土曜日|どようび|Sabtu","日曜日|にちようび|Minggu")
  week.forEach { val p=it.split("|"); add(p[0],p[1],p[1],"hari ${p[2]}","Time/Numbers/Counters",1) }
  // Jam & menit
  val hours = listOf("いちじ","にじ","さんじ","よじ","ごじ","ろくじ","しちじ","はちじ","くじ","じゅうじ","じゅういちじ","じゅうにじ")
  hours.forEachIndexed { i,kana -> add("${i+1}時",kana,"jam ${i+1}","jam ${i+1}:00","Time/Numbers/Counters",5) }
  listOf(5,10,15,20,25,30,35,40,45,50,55).forEach { m -> add("${m}分", if(m==30) "さんじゅっぷん" else "${m}ふん/ぷん","$m fun/pun","$m menit","Time/Numbers/Counters",5) }
  // Kata penolong bilangan (counter) x angka 1-10
  val counters = listOf(Triple("本","ほん/ぽん/ぼん","benda panjang (botol, pena)"),Triple("枚","まい","benda tipis (kertas, baju)"),Triple("個","こ","benda kecil"),Triple("人","にん/ひとり/ふたり","orang"),Triple("匹","ひき/ぴき/びき","hewan kecil"),Triple("台","だい","mesin/kendaraan"),Triple("冊","さつ","buku"),Triple("杯","はい/ぱい/ばい","gelas/cangkir"),Triple("件","けん","perkara/dokumen"),Triple("回","かい","kali (frekuensi)"))
  counters.forEach { (c,kana,desc) -> for (n in 1..10) add("${onesJp[n]}$c","${onesKana[n]} + $kana","$n + counter","$n buah — penolong bilangan untuk $desc","Time/Numbers/Counters",13) }
  counters.forEach { (c,kana,desc) -> for (n in 11..20) { val tensJp = if(n==20) "二十" else "十${onesJp[n-10]}"; val tensKana = if(n==20) "にじゅう" else "じゅう${onesKana[n-10]}"; add("$tensJp$c","$tensKana + $kana","$n + counter","$n buah — penolong bilangan untuk $desc","Time/Numbers/Counters",13) } }
  // Durasi: jam, hari, minggu, bulan, tahun
  for (n in 1..24) add("${n}時間","${n}じかん","$n jikan","durasi $n jam","Time/Numbers/Counters",5)
  for (n in 1..10) add("${n}週間","${n}しゅうかん","$n shuukan","durasi $n minggu","Time/Numbers/Counters",5)
  for (n in 1..12) add("${n}か月","${n}かげつ","$n kagetsu","durasi $n bulan","Time/Numbers/Counters",5)
  for (n in 1..20) add("${n}歳","${n}さい","$n sai","umur $n tahun","Time/Numbers/Counters",2)
  for (y in 1990..2030) add("${y}年","${y}ねん","$y nen","tahun $y","Time/Numbers/Counters",2)
  // Bentuk kata kerja: masu / te / nai / ta untuk kata kerja aksi dari kosakata dasar
  val verbs = (SeedData.baseVocab + SeedData.baseVocab2).map{ it.split(";") }.filter{ it[4]=="Actions" || it[0].endsWith("する") }
  verbs.forEach { p ->
   val jp=p[0]; val kana=p[1]
   add("$jp (〜ます形)", "$kana (bentuk sopan)", "${p[2]} — bentuk masu", "${p[3]} (bentuk sopan 〜ます)", "Actions", 5)
   add("$jp (〜て形)", "$kana (bentuk te)", "${p[2]} — bentuk te", "${p[3]} (bentuk 〜て, untuk menyambung kalimat)", "Actions", 19)
   add("$jp (〜ない形)", "$kana (bentuk nai)", "${p[2]} — bentuk nai", "tidak ${p[3]} (bentuk negatif 〜ない)", "Actions", 20)
   add("$jp (〜た形)", "$kana (bentuk ta)", "${p[2]} — bentuk ta", "${p[3]} (bentuk lampau 〜た)", "Actions", 8)
   add("$jp (〜ましょう)", "$kana (bentuk ajakan)", "${p[2]} — bentuk mashou", "ayo ${p[3]} (ajakan sopan 〜ましょう)", "Actions", 14)
   add("$jp (〜たい)", "$kana (bentuk tai)", "${p[2]} — bentuk tai", "ingin ${p[3]} (keinginan 〜たい)", "Actions", 18)
  }
  // Kosakata tempat kerja tambahan per modul Workplace (pelajaran 37-40 dst.)
  val work = listOf("夜勤|やきん|yakin|shift malam","早番|はやばん|hayaban|shift pagi","遅番|おそばん|osoban|shift siang/sore","出勤|しゅっきん|shukkin|masuk kerja","退勤|たいきん|taikin|pulang kerja","欠勤|けっきん|kekkin|absen kerja","有給|ゆうきゅう|yuukyuu|cuti berbayar","シフト表|シフトひょう|shifuto-hyou|tabel shift","点検|てんけん|tenken|inspeksi/pemeriksaan","清掃|せいそう|seisou|pembersihan (formal)","整理|せいり|seiri|merapikan","整頓|せいとん|seiton|menata rapi","危険|きけん|kiken|bahaya","非常口|ひじょうぐち|hijouguchi|pintu darurat","ヘルメット|ヘルメット|herumetto|helm keselamatan","手袋|てぶくろ|tebukuro|sarung tangan","マスク|マスク|masuku|masker","耳栓|みみせん|mimisen|penyumbat telinga","電源|でんげん|dengen|sumber daya/listrik","スイッチ|スイッチ|suicchi|saklar","故障|こしょう|koshou|kerusakan mesin","修理|しゅうり|shuuri|perbaikan","交換|こうかん|koukan|penggantian suku cadang","在庫|ざいこ|zaiko|stok/persediaan","納品|のうひん|nouhin|pengiriman barang masuk","出荷|しゅっか|shukka|pengiriman barang keluar","伝票|でんぴょう|denpyou|slip/dokumen transaksi","日報|にっぽう|nippou|laporan harian","申し送り|もうしおくり|moushiokuri|serah terima informasi shift")
  work.forEachIndexed { i,line -> val p=line.split("|"); add(p[0],p[1],p[2],p[3], "Work/Workplace", 37+(i%4)) }
  return out
 }
 private fun buildKanji(): List<Kanji> {
  val out = mutableListOf<Kanji>()
  SeedData.kanjiLines.forEachIndexed { i, line ->
   val p = line.split(";"); if (p.size < 7) return@forEachIndexed
   val ex = p[6]
   out += Kanji(track="JFT", level=levelForLesson((i%54)+1), lesson=(i%54)+1, character=p[0], meaningId=p[1], onYomi=p[2], kunYomi=p[3], radicals=p[4],
    strokeCount=p[5].toIntOrNull()?:0, strokeOrder="Tulis ${p[0]} dalam ${p[5]} goresan mengikuti urutan standar KanjiVG (kiri ke kanan, atas ke bawah).",
    svgData=KanjiSvg.assetPath(p[0]) ?: "", examples=ex)
   if (i < 100) out += Kanji(track="JLPT", level="N5", lesson=(i%50)+1, character=p[0], meaningId=p[1], onYomi=p[2], kunYomi=p[3], radicals=p[4],
    strokeCount=p[5].toIntOrNull()?:0, strokeOrder="Tulis ${p[0]} dalam ${p[5]} goresan mengikuti urutan standar KanjiVG.", svgData=KanjiSvg.assetPath(p[0]) ?: "", examples=ex)
  }
  SeedData.extraKanji.split(",").forEachIndexed { i, item ->
   val parts = item.split(":"); if (parts.size<2) return@forEachIndexed
   val ch = parts[0].trim(); val meaning = parts[1].trim()
   out += Kanji(track="JFT", level="A2.2", lesson=37+(i%18), character=ch, meaningId=meaning, onYomi="— (lihat contoh kata)", kunYomi="— (lihat contoh kata)", radicals=ch.take(1),
    strokeCount=0, strokeOrder="Ikuti urutan goresan standar KanjiVG untuk $ch.", svgData=KanjiSvg.assetPath(ch) ?: "", examples="$ch — $meaning")
  }
  listOf("N4","N3","N2","N1").forEachIndexed { li, lvl ->
   SeedData.kanjiLines.take(50).forEachIndexed { i, line -> val p=line.split(";"); if(p.size<7) return@forEachIndexed
    out += Kanji(track="JLPT", level=lvl, lesson=(i%20)+1, character=p[0], meaningId=p[1], onYomi=p[2], kunYomi=p[3], radicals=p[4], strokeCount=p[5].toIntOrNull()?:0,
     strokeOrder="Urutan goresan standar KanjiVG untuk ${p[0]}.", svgData=KanjiSvg.assetPath(p[0]) ?: "", examples=p[6]) }
  }
  return out
 }
 private fun buildCanDos(): List<CanDo> {
  val out = mutableListOf<CanDo>()
  SeedData.lessons.forEachIndexed { i, (title, cat, stmt) ->
   out += CanDo(track="JFT", level=levelForLesson(i+1), lesson=i+1, category=cat, titleJp=title, titleId=title, statementId=stmt)
  }
  listOf("N5","N4","N3","N2","N1").forEach { lvl ->
   listOf("Vocab","Kanji","Grammar","Reading","Listening").forEachIndexed { i, sec ->
    out += CanDo(track="JLPT", level=lvl, lesson=i+1, category=sec, titleJp="$lvl $sec", titleId="$lvl — $sec", statementId="Saya bisa menyelesaikan bagian $sec level $lvl sesuai target belajar saya")
   }
  }
  return out
 }
 private fun buildDialogues(vocab: List<Vocab>): List<Dialogue> {
  val out = mutableListOf<Dialogue>()
  SeedData.lessons.forEachIndexed { i, (title, cat, stmt) ->
   val lesson = i+1; val words = vocab.filter{ it.lesson==lesson }.take(3)
   val w1 = words.getOrNull(0); val w2 = words.getOrNull(1)
   val lines = listOf(
    "A|すみません、${w1?.japanese ?: "日本語"}はどういう意味ですか。|sumimasen, ${w1?.romaji ?: "nihongo"} wa dou iu imi desu ka|Permisi, apa arti \"${w1?.meaningId ?: "bahasa Jepang"}\"?",
    "B|それは「${w1?.meaningId ?: "bahasa Jepang"}」という意味です。|sore wa \"${w1?.meaningId ?: ""}\" to iu imi desu|Itu artinya \"${w1?.meaningId ?: "bahasa Jepang"}\".",
    "A|ありがとうございます。${w2?.japanese ?: ""}も教えてください。|arigatou gozaimasu. ${w2?.romaji ?: ""} mo oshiete kudasai|Terima kasih. Tolong ajari juga \"${w2?.meaningId ?: ""}\".",
    "B|いいですよ。一緒に練習しましょう。|ii desu yo. issho ni renshuu shimashou|Boleh. Ayo berlatih bersama.",
    "A|はい、よろしくお願いします。|hai, yoroshiku onegai shimasu|Baik, mohon bantuannya."
   ).joinToString("\n")
   out += Dialogue(track="JFT", level=levelForLesson(lesson), lesson=lesson, kind="dialogue", title="Dialog: $title", canDo=stmt, lines=lines)
   // Format 4 kolom yang sama seperti dialog: Pembicara|Jepang|Romaji|Indonesia (perbaikan bug A1;
   // format lama hanya 3 kolom sehingga tidak pernah lolos filter tampilan dan kartunya kosong).
   val reading = listOf(
    "担当|お知らせです。時間と場所を確認してください。|oshirase desu. jikan to basho wo kakunin shite kudasai.|Ini pengumuman tentang $title. Tolong periksa waktu dan tempatnya.",
    "担当|分からないことがあれば、連絡してください。|wakaranai koto ga areba, renraku shite kudasai.|Jika ada yang tidak dimengerti, silakan hubungi kami."
   ).joinToString("\n")
   out += Dialogue(track="JFT", level=levelForLesson(lesson), lesson=lesson, kind="reading", title="Bacaan: $title", canDo=stmt, lines=reading)
   val listening = listOf(
    "アナウンス|みなさん、時間です。準備してください。|minasan, jikan desu. junbi shite kudasai.|Hadirin sekalian, sudah waktunya: $title. Mohon bersiap."
   ).joinToString("\n")
   out += Dialogue(track="JFT", level=levelForLesson(lesson), lesson=lesson, kind="listening", title="Menyimak: $title", canDo=stmt, lines=listening)
   if (cat=="Working") {
    val workLines = listOf(
     "上司|おはようございます。今日の作業を確認します。|ohayou gozaimasu. kyou no sagyou wo kakunin shimasu|Selamat pagi. Kita periksa pekerjaan hari ini.",
     "上司|まず、安全を確認してください。ヘルメットをかぶってください。|mazu anzen wo kakunin shite kudasai. herumetto wo kabutte kudasai|Pertama, periksa keselamatan. Pakailah helm.",
     "私|分かりました。終わったら報告します。|wakarimashita. owattara houkoku shimasu|Baik, saya mengerti. Setelah selesai saya akan melapor.",
     "上司|危ないときは、すぐ機械を止めて連絡してください。|abunai toki wa sugu kikai wo tomete renraku shite kudasai|Kalau berbahaya, segera hentikan mesin dan hubungi saya.",
     "私|はい、注意します。|hai, chuui shimasu|Baik, saya akan berhati-hati."
    ).joinToString("\n")
    out += Dialogue(track="JFT", level=levelForLesson(lesson), lesson=lesson, kind="workplace", title="Tempat Kerja: $title", canDo=stmt, lines=workLines)
   }
  }
  // Salinan JLPT memakai mesin & layar yang sama (kualitas sama, hanya track/level berbeda).
  // Perbaikan bug A2: salin SEMUA jenis (dialog, bacaan, menyimak, tempat kerja), bukan dialog saja.
  val jftDialogues = out.toList()
  jftDialogues.filter{ it.kind=="dialogue" }.take(50).forEachIndexed { i, d ->
   out += Dialogue(track="JLPT", level="N5", lesson=i+1, kind=d.kind, title=d.title.replace("Dialog:","Dialog N5:"), canDo=d.canDo, lines=d.lines)
  }
  jftDialogues.filter{ it.kind=="reading" }.take(50).forEachIndexed { i, d ->
   out += Dialogue(track="JLPT", level="N5", lesson=i+1, kind=d.kind, title=d.title.replace("Bacaan:","Bacaan N5:"), canDo=d.canDo, lines=d.lines)
  }
  jftDialogues.filter{ it.kind=="listening" }.take(50).forEachIndexed { i, d ->
   out += Dialogue(track="JLPT", level="N5", lesson=i+1, kind=d.kind, title=d.title.replace("Menyimak:","Menyimak N5:"), canDo=d.canDo, lines=d.lines)
  }
  jftDialogues.filter{ it.kind=="workplace" }.forEachIndexed { i, d ->
   out += Dialogue(track="JLPT", level="N5", lesson=i+1, kind=d.kind, title=d.title.replace("Tempat Kerja:","Tempat Kerja N5:"), canDo=d.canDo, lines=d.lines)
  }
  return out
 }
}
