package com.musa.jftjapanese.ui
import android.app.Activity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.musa.jftjapanese.data.*
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import com.musa.jftjapanese.util.Fsrs
import com.musa.jftjapanese.util.Grade
import com.musa.jftjapanese.util.KanjiSvg
import com.musa.jftjapanese.util.TtsManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class Tab{ HOME, LEARN, QUIZ, MOCK, SEARCH, SETTINGS }
enum class LearnMode{ SRS, KANA, FLASH, KANJI, GRAMMAR, DIALOGUE, WORKPLACE, READING, LISTENING }

@Composable fun JftAppRoot(vm: AppViewModel = viewModel()){
 val settings by vm.settings.collectAsState()
 val scheme = if(settings.darkMode) darkColorScheme() else lightColorScheme()
 val typo = Typography(bodyLarge = TextStyle(fontSize = 20.sp, lineHeight = 28.sp), bodyMedium = TextStyle(fontSize = 18.sp, lineHeight = 26.sp),
  titleLarge = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Bold), titleMedium = TextStyle(fontSize = 22.sp, fontWeight = FontWeight.Bold),
  headlineSmall = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold))
 MaterialTheme(colorScheme = scheme, typography = typo){
  var tab by remember{ mutableStateOf(Tab.HOME) }
  Scaffold(bottomBar = { NavigationBar{
   listOf(Tab.HOME to Icons.Default.Home, Tab.LEARN to Icons.Default.MenuBook, Tab.QUIZ to Icons.Default.Help, Tab.MOCK to Icons.Default.Timer, Tab.SEARCH to Icons.Default.Search, Tab.SETTINGS to Icons.Default.Settings).forEach{ (t,icon) ->
    NavigationBarItem(selected = tab==t, onClick = { tab=t }, icon = { Icon(icon, null) }, label = { Text(when(t){Tab.HOME->"Beranda";Tab.LEARN->"Belajar";Tab.QUIZ->"Kuis";Tab.MOCK->"Ujian";Tab.SEARCH->"Cari";Tab.SETTINGS->"Atur"}) })
   }
  }}){ pad ->
   Box(Modifier.padding(pad)){
    when(tab){ Tab.HOME->HomeScreen(vm){ tab=it }; Tab.LEARN->LearnScreen(vm); Tab.QUIZ->QuizScreen(vm,false); Tab.MOCK->MockScreen(vm); Tab.SEARCH->SearchScreen(vm); Tab.SETTINGS->SettingsScreen(vm) }
   }
  }
 }
}
// TextStyle helper (compose ui.text)
typealias TextStyle = androidx.compose.ui.text.TextStyle

@Composable fun HomeScreen(vm: AppViewModel, go:(Tab)->Unit){
 val settings by vm.settings.collectAsState()
 val candosJft by vm.candosJft.collectAsState(); val candosJlpt by vm.candosJlpt.collectAsState()
 val srs by vm.srsAll.collectAsState(); val results by vm.results.collectAsState()
 val track = settings.track
 val candos = if(track=="JFT") candosJft else candosJlpt
 val done = candos.count{ it.completed }; val due = srs.count{ it.dueEpoch<=System.currentTimeMillis() && it.track==track }
 LaunchedEffect(Unit){ vm.store.touchStreak() }
 LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)){
  item{ Text("Belajar Bahasa Jepang", style = MaterialTheme.typography.titleLarge) }
  item{ Text("JFT-Basic adalah jalur bawaan. JLPT memakai mesin, layar, dan kualitas yang sama — bedanya hanya kedalaman materi dan jalur bawaan.") }
  item{ Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
   FilterChip(selected = track=="JFT", onClick = { vm.viewModelScopeLaunchTrack("JFT") }, label = { Text("JFT-Basic (bawaan)") })
   FilterChip(selected = track=="JLPT", onClick = { vm.viewModelScopeLaunchTrack("JLPT") }, label = { Text("JLPT") })
  } }
  item{ Card(Modifier.fillMaxWidth()){ Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)){
   Text(if(track=="JFT") "Kemajuan Can-do JFT" else "Kemajuan JLPT", style = MaterialTheme.typography.titleMedium)
   LinearProgressIndicator(progress = { if(candos.isEmpty()) 0f else done.toFloat()/candos.size }, modifier = Modifier.fillMaxWidth())
   Text("$done dari ${candos.size} target selesai")
   Text("Kartu SRS jatuh tempo: $due")
   Text("Target harian: ${settings.dailyGoalMinutes} menit • Streak: ${settings.streak} hari")
   Text("Ukuran sesi SRS: ${settings.sessionSize} kartu (10/20/50 bisa diatur di menu Atur)")
  } } }
  if(track=="JLPT"){ item{ Text("Level JLPT — ketuk untuk membuka materi level itu di tab Belajar", style = MaterialTheme.typography.titleMedium) }
   item{ LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)){ items(listOf("N5","N4","N3","N2","N1")){ lvl -> AssistChip(onClick = { go(Tab.LEARN) }, label = { Text("$lvl: Kosakata • Kanji • Tata Bahasa • Bacaan • Menyimak") }) } } } }
  item{ Text("Can-do / Target", style = MaterialTheme.typography.titleMedium) }
  items(candos.take(60)){ c -> Card(Modifier.fillMaxWidth().clickable{ vm.toggleCanDo(c) }){ Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)){
   Icon(if(c.completed) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked, null)
   Column{ Text("${c.level} • Pelajaran ${c.lesson} • ${c.category}", fontWeight = FontWeight.Bold); Text(c.statementId) }
  } } }
  item{ Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
   Button(onClick = { go(Tab.LEARN) }){ Text("Mulai Belajar") }; Button(onClick = { go(Tab.QUIZ) }){ Text("Kuis") }; Button(onClick = { go(Tab.MOCK) }){ Text("Ujian Simulasi") }
  } }
  if(results.isNotEmpty()){ item{ Text("Hasil Terakhir", style = MaterialTheme.typography.titleMedium) }
   items(results.take(5)){ r -> Text("${r.type} ${r.track}: ${r.score}/${r.maxScore} — ${r.detail}") } }
 }
}
fun AppViewModel.viewModelScopeLaunchTrack(t:String){ kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch { store.setTrack(t) } }

@Composable fun LearnScreen(vm: AppViewModel){
 val settings by vm.settings.collectAsState()
 val ctx = LocalContext.current; val tts = remember{ TtsManager(ctx) }
 DisposableEffect(Unit){ onDispose{ tts.shutdown() } }
 // Mode terakhir disimpan persisten (review item 4): kembali ke tab Belajar membuka mode yang sama.
 val scope = rememberCoroutineScope()
 val mode = runCatching{ LearnMode.valueOf(settings.learnMode) }.getOrDefault(LearnMode.FLASH)
 Column(Modifier.fillMaxSize().padding(12.dp)){
  LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)){ items(LearnMode.values().toList()){ m ->
   FilterChip(selected = mode==m, onClick = { scope.launch{ vm.store.setLearnMode(m.name) } }, label = { Text(when(m){LearnMode.SRS->"SRS Jatuh Tempo";LearnMode.KANA->"Kana";LearnMode.FLASH->"Kartu";LearnMode.KANJI->"Kanji";LearnMode.GRAMMAR->"Tata Bahasa";LearnMode.DIALOGUE->"Dialog";LearnMode.WORKPLACE->"Tempat Kerja";LearnMode.READING->"Bacaan";LearnMode.LISTENING->"Menyimak"}) })
  } }
  Spacer(Modifier.height(8.dp))
  when(mode){ LearnMode.SRS->SrsReviewScreen(vm, settings); LearnMode.KANA->KanaTrainer(tts, settings); LearnMode.FLASH->Flashcards(vm, settings, tts)
   LearnMode.KANJI->KanjiSection(vm, settings, tts); LearnMode.GRAMMAR->GrammarSection(vm)
   LearnMode.DIALOGUE->DialogueSection(vm, settings, tts, "dialogue"); LearnMode.WORKPLACE->DialogueSection(vm, settings, tts, "workplace")
   LearnMode.READING->DialogueSection(vm, settings, tts, "reading"); LearnMode.LISTENING->DialogueSection(vm, settings, tts, "listening") }
 }
}
@Composable fun KanaTrainer(tts:TtsManager, settings:Settings){
 var katakana by remember{ mutableStateOf(false) }; var revealed by remember{ mutableStateOf<Int?>(null) }
 var quizIdx by remember{ mutableStateOf<Int?>(null) }; var quizMsg by remember{ mutableStateOf("") }
 val chars = if(katakana) SeedData.kanaKatakana else SeedData.kanaHiragana
 Column{ Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
   FilterChip(selected=!katakana, onClick={katakana=false}, label={Text("Hiragana")}); FilterChip(selected=katakana, onClick={katakana=true}, label={Text("Katakana")})
   Button(onClick={ quizIdx = Random.nextInt(chars.length); quizMsg="" }){ Text("Mode Kuis Kana") } }
  if(quizIdx!=null){ val i=quizIdx!!; Text("Kana apa ini: ${chars[i]}", style=MaterialTheme.typography.titleMedium)
   LazyRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){ items(SeedData.kanaRomaji.shuffled(Random(i*7+3)).take(4).let{ opts -> if(opts.contains(SeedData.kanaRomaji[i])) opts else opts.drop(1)+SeedData.kanaRomaji[i] }){ opt ->
    Button(onClick={ quizMsg = if(opt==SeedData.kanaRomaji[i]) "Benar! ${chars[i]} dibaca $opt." else "Belum tepat. ${chars[i]} dibaca ${SeedData.kanaRomaji[i]}."; tts.speak(chars[i].toString(), settings.ttsSpeed) }){ Text(opt) } } }
   if(quizMsg.isNotBlank()) Text(quizMsg) }
  LazyVerticalGrid(columns=GridCells.Adaptive(72.dp), verticalArrangement=Arrangement.spacedBy(6.dp), horizontalArrangement=Arrangement.spacedBy(6.dp)){
   gridItems(chars.toList().indices.toList()){ i -> Card(Modifier.clickable{ revealed=i; tts.speak(chars[i].toString(), settings.ttsSpeed) }){ Column(Modifier.padding(10.dp)){ Text(chars[i].toString(), fontSize=30.sp); if(revealed==i) Text(SeedData.kanaRomaji[i]) } } }
  }
 }
}
@Composable fun Flashcards(vm:AppViewModel, settings:Settings, tts:TtsManager){
 val vocabAll by vm.vocabAll.collectAsState()
 // Posisi kartu (deck/level/indeks) dibaca dari DataStore, bukan remember (review item 4):
 // pindah tab atau menutup aplikasi tidak lagi mengembalikan posisi ke kartu 1.
 val scope = rememberCoroutineScope()
 val deck: String? = settings.flashDeck.ifEmpty{ null }; val level: String? = settings.flashLevel.ifEmpty{ null }
 val idx = settings.flashIdx
 var flipped by remember{ mutableStateOf(false) }
 fun saveFlash(d:String?, l:String?, i:Int){ scope.launch{ vm.store.setFlash(d?:"", l?:"", i) } }
 val poolAll = vocabAll.filter{ it.track==settings.track && (deck==null || it.deck==deck) && (level==null || it.level==level) }
 val dueLimit = settings.sessionSize
 val pool = poolAll.take(500)
 Column{ Text("Kartu Kosakata — ${settings.track}", style=MaterialTheme.typography.titleMedium)
  LazyRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){ item{ FilterChip(selected=deck==null, onClick={ saveFlash(null, level, 0); flipped=false }, label={Text("Semua Deck")}) }
   items(SeedData.decks){ d -> FilterChip(selected=deck==d, onClick={ saveFlash(d, level, 0); flipped=false }, label={Text(d)}) } }
  LazyRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){ items(listOf("A1","A2.1","A2.2","N5","N4","N3","N2","N1")){ l -> FilterChip(selected=level==l, onClick={ saveFlash(deck, if(level==l) null else l, 0); flipped=false }, label={Text(l)}) } }
  if(pool.isEmpty()){ Text("Belum ada kartu untuk filter ini. Pilih deck/level lain.") ; return@Column }
  val v = pool[idx % pool.size]
  Card(Modifier.fillMaxWidth().clickable{ flipped=!flipped }){ Column(Modifier.padding(20.dp), verticalArrangement=Arrangement.spacedBy(8.dp)){
   Text("Pelajaran ${v.lesson} • ${v.deck} • ${v.level} • Kartu ${idx%pool.size+1}/${pool.size} (sesi maks $dueLimit)")
   if(!flipped){ if(settings.showFurigana) Text(v.kana); Text(v.japanese, fontSize=44.sp, fontWeight=FontWeight.Bold); if(settings.showRomaji) Text(v.romaji); Text("Ketuk kartu untuk melihat arti") }
   else { Text(v.meaningId, fontSize=28.sp, fontWeight=FontWeight.Bold); Text("Contoh: ${v.exampleJp}"); if(settings.showRomaji) Text(v.exampleRomaji); Text(v.exampleId) }
  } }
  Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){
   OutlinedButton(onClick={ if(idx>0) saveFlash(deck, level, idx-1); flipped=false }){ Text("Sebelumnya") }
   Button(onClick={ tts.speak(v.japanese, settings.ttsSpeed) }){ Icon(Icons.Default.VolumeUp,null); Text("Dengar") }
   Button(onClick={ saveFlash(deck, level, idx+1); flipped=false }){ Text("Berikutnya") } }
  Text("Nilai ingatanmu (SRS FSRS-like):")
  Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){
   Button(onClick={ vm.reviewVocab(v, Grade.AGAIN); saveFlash(deck, level, idx+1); flipped=false }){ Text("Lagi") }
   Button(onClick={ vm.reviewVocab(v, Grade.HARD); saveFlash(deck, level, idx+1); flipped=false }){ Text("Sulit") }
   Button(onClick={ vm.reviewVocab(v, Grade.GOOD); saveFlash(deck, level, idx+1); flipped=false }){ Text("Baik") }
   Button(onClick={ vm.reviewVocab(v, Grade.EASY); saveFlash(deck, level, idx+1); flipped=false }){ Text("Mudah") } }
 }
}
@Composable fun KanjiSection(vm:AppViewModel, settings:Settings, tts:TtsManager){
 val list = if(settings.track=="JFT") vm.kanjiJft.collectAsState().value else vm.kanjiJlpt.collectAsState().value
 val vocabAll by vm.vocabAll.collectAsState()
 var selected by remember{ mutableStateOf<Kanji?>(null) }
 val sel = selected
 if(sel!=null){ Column(Modifier.verticalScroll(rememberScrollState())){
   Button(onClick={ selected=null }){ Text("Kembali ke daftar kanji") }
   Text(sel.character, fontSize=84.sp, fontWeight=FontWeight.Bold); Text("Arti: ${sel.meaningId}", style=MaterialTheme.typography.titleMedium)
   Text("On'yomi: ${sel.onYomi}"); Text("Kun'yomi: ${sel.kunYomi}"); Text("Radikal: ${sel.radicals}")
   KanjiStrokeViewer(sel)
   Text("Contoh kata:", fontWeight=FontWeight.Bold); Text(sel.examples)
   Text("Kosakata yang memakai kanji ini:", fontWeight=FontWeight.Bold)
   vocabAll.filter{ it.japanese.contains(sel.character.take(1)) }.take(8).forEach{ v -> Text("• ${v.japanese} (${v.kana}) — ${v.meaningId}") }
   Button(onClick={ tts.speak(sel.character, settings.ttsSpeed) }){ Text("Dengar Pelafalan") }
 } ; return }
 LazyColumn(verticalArrangement=Arrangement.spacedBy(6.dp)){
  item{ Text("Kanji — ${settings.track} (${list.size} kanji)", style=MaterialTheme.typography.titleMedium) }
  items(list.take(400)){ k -> Card(Modifier.fillMaxWidth().clickable{ selected=k }){ Row(Modifier.padding(12.dp), horizontalArrangement=Arrangement.spacedBy(12.dp)){
   Text(k.character, fontSize=36.sp, fontWeight=FontWeight.Bold); Column{ Text(k.meaningId, fontWeight=FontWeight.Bold); Text("On: ${k.onYomi} • Kun: ${k.kunYomi} • ${k.level} Pelajaran ${k.lesson}") } } } }
 }
}
@Composable fun GrammarSection(vm:AppViewModel){
 val settings by vm.settings.collectAsState()
 val list = if(settings.track=="JFT") vm.grammarJft.collectAsState().value else vm.grammarJlpt.collectAsState().value
 var expanded by remember{ mutableStateOf<Int?>(null) }
 LazyColumn(verticalArrangement=Arrangement.spacedBy(6.dp)){
  item{ Text("Kartu Tata Bahasa — ${settings.track} (${list.size} pola)", style=MaterialTheme.typography.titleMedium) }
  items(list){ g -> Card(Modifier.fillMaxWidth().clickable{ expanded = if(expanded==g.id) null else g.id }){ Column(Modifier.padding(12.dp)){
   Text(g.pattern, fontWeight=FontWeight.Bold, fontSize=22.sp); Text("Rumus: ${g.formula}")
   if(expanded==g.id){ Text("Contoh: ${g.exampleJp}"); if(settings.showRomaji) Text(g.exampleRomaji); Text("Arti: ${g.exampleId}"); Text("Kesalahan umum: ${g.commonMistake}") }
  } } }
 }
}

data class DialogueLine(val speaker:String, val japanese:String, val romaji:String, val indonesian:String)
/** Parser baris dialog (perbaikan bug A1). Format baku 4 kolom: Pembicara|Jepang|Romaji|Indonesia.
 *  Data lama bacaan/menyimak hanya 3 kolom (Jepang|Romaji|Indonesia) dan dulu dibuang diam-diam
 *  oleh filter p.size>=4 sehingga kartunya tampil kosong; sekarang kedua format ditampilkan. */
fun parseDialogueLine(line:String): DialogueLine? {
 val p = line.split("|")
 return when {
  p.size>=4 -> DialogueLine(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim())
  p.size==3 -> DialogueLine("", p[0].trim(), p[1].trim(), p[2].trim())
  p.size==2 -> DialogueLine("", p[0].trim(), "", p[1].trim())
  else -> null
 }
}
@Composable fun DialogueSection(vm:AppViewModel, settings:Settings, tts:TtsManager, kind:String){
 val src = if(settings.track=="JFT") vm.dialoguesJft.collectAsState().value else vm.dialoguesJlpt.collectAsState().value
 val list = src.filter{ it.kind==kind }
 var speed by remember{ mutableStateOf(settings.ttsSpeed) }
 LazyColumn(verticalArrangement=Arrangement.spacedBy(8.dp)){
  item{ Text(when(kind){"dialogue"->"Pemutar Dialog";"workplace"->"Modul Tempat Kerja: shift, kehadiran, instruksi, tanda keselamatan, laporan, alat & mesin";"reading"->"Bacaan: pengumuman, jadwal, formulir, pesan";else->"Menyimak: pengumuman, toko, instruksi kerja"}, style=MaterialTheme.typography.titleMedium) }
  item{ Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){ Text("Kecepatan TTS:"); FilterChip(selected=speed==0.7f, onClick={speed=0.7f}, label={Text("0.7x")}); FilterChip(selected=speed==1.0f, onClick={speed=1.0f}, label={Text("1x")}) } }
  items(list){ d -> Card(Modifier.fillMaxWidth()){ Column(Modifier.padding(12.dp), verticalArrangement=Arrangement.spacedBy(6.dp)){
   Text(d.title, fontWeight=FontWeight.Bold, fontSize=22.sp); Text("Can-do: ${d.canDo}")
   d.lines.lines().mapNotNull{ parseDialogueLine(it) }.forEach{ dl ->
    Text(if(dl.speaker.isNotBlank()) "${dl.speaker}: ${dl.japanese}" else dl.japanese)
    if(settings.showRomaji && dl.romaji.isNotBlank()) Text(dl.romaji)
    if(dl.indonesian.isNotBlank()) Text(dl.indonesian) }
   Button(onClick={ tts.speakLines(d.lines.lines().mapNotNull{ parseDialogueLine(it)?.japanese }, speed) }){ Icon(Icons.Default.PlayArrow,null); Text("Putar dengan TTS (ja-JP)") }
  } } }
 }
}

data class QuizQ(val prompt:String, val options:List<String>, val correct:Int, val explanation:String, val section:String, val weakKey:String, val speakText:String="")
fun buildVocabQuestions(pool:List<Vocab>, count:Int, seed:Int): List<QuizQ> {
 if(pool.size<4) return emptyList()
 val rnd = Random(seed); val chosen = pool.shuffled(rnd).take(count)
 return chosen.map{ v ->
  val others = pool.filter{ it.id!=v.id }.shuffled(rnd).take(3).map{ it.meaningId }
  val opts = (others + v.meaningId).shuffled(rnd)
  QuizQ(prompt="Apa arti: ${v.japanese} (${v.kana}${if(v.romaji.isNotBlank()) ", "+v.romaji else ""})?", options=opts, correct=opts.indexOf(v.meaningId),
   explanation="Jawaban: ${v.meaningId}. Contoh: ${v.exampleJp} — ${v.exampleId}", section="Kosakata", weakKey=v.deck, speakText=v.japanese) }
}
fun buildKanjiQuestions(pool:List<Kanji>, count:Int, seed:Int): List<QuizQ> {
 if(pool.size<4) return emptyList(); val rnd=Random(seed); val chosen=pool.shuffled(rnd).take(count)
 return chosen.map{ k -> val others=pool.filter{it.id!=k.id}.shuffled(rnd).take(3).map{it.meaningId}; val opts=(others+k.meaningId).shuffled(rnd)
  QuizQ("Apa arti kanji ${k.character} (on: ${k.onYomi})?", opts, opts.indexOf(k.meaningId), "Jawaban: ${k.meaningId}. Contoh: ${k.examples}", "Kanji", "Kanji ${k.character}", k.character) }
}
fun buildGrammarQuestions(pool:List<Grammar>, count:Int, seed:Int): List<QuizQ> {
 if(pool.size<4) return emptyList(); val rnd=Random(seed); val chosen=pool.shuffled(rnd).take(count)
 return chosen.map{ g -> val others=pool.filter{it.id!=g.id}.shuffled(rnd).take(3).map{it.pattern}; val opts=(others+g.pattern).shuffled(rnd)
  QuizQ("Pola apa yang tepat untuk kalimat ini?\n${g.exampleJp}\n(${g.exampleId})", opts, opts.indexOf(g.pattern), "Jawaban: ${g.pattern} — rumus ${g.formula}. Kesalahan umum: ${g.commonMistake}", "Tata Bahasa", g.pattern) }
}

@Composable fun QuizScreen(vm:AppViewModel, isMock:Boolean){
 val settings by vm.settings.collectAsState(); val vocabAll by vm.vocabAll.collectAsState()
 val ctx=LocalContext.current; val tts=remember{ TtsManager(ctx) }; DisposableEffect(Unit){ onDispose{ tts.shutdown() } }
 var kind by remember{ mutableStateOf("vocab") }; var restart by remember{ mutableStateOf(0) }
 var idx by remember{ mutableStateOf(0) }; var chosen by remember{ mutableStateOf<Int?>(null) }; var score by remember{ mutableStateOf(0) }; var saved by remember{ mutableStateOf(false) }
 val pool = vocabAll.filter{ it.track==settings.track }
 val kanjiList = if(settings.track=="JFT") vm.kanjiJft.collectAsState().value else vm.kanjiJlpt.collectAsState().value
 val grammarList = if(settings.track=="JFT") vm.grammarJft.collectAsState().value else vm.grammarJlpt.collectAsState().value
 val questions = remember(kind, restart, pool.size, kanjiList.size, grammarList.size){ when(kind){
  "kanji"->buildKanjiQuestions(kanjiList.filter{ settings.track=="JFT" || it.level=="N5" || true }, 10, restart*31+7)
  "grammar"->buildGrammarQuestions(grammarList, 10, restart*17+3)
  "listening"->buildVocabQuestions(pool, 10, restart*13+5)
  else->buildVocabQuestions(pool, 10, restart*11+1) } }
 Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement=Arrangement.spacedBy(10.dp)){
  Text(if(isMock) "Ujian Simulasi" else "Kuis — ${settings.track}", style=MaterialTheme.typography.titleLarge)
  LazyRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){ items(listOf("vocab" to "Arti Kosakata","kanji" to "Bacaan/Arti Kanji","grammar" to "Isi Kosong Tata Bahasa","listening" to "Menyimak (TTS)")){ (k,label) ->
   FilterChip(selected=kind==k, onClick={kind=k; idx=0; chosen=null; score=0; saved=false; restart++}, label={Text(label)}) } }
  if(questions.isEmpty()){ Text("Materi masih dimuat. Tunggu sebentar lalu kembali ke tab ini."); return@Column }
  if(idx>=questions.size){ Text("Selesai! Skor: $score dari ${questions.size}", style=MaterialTheme.typography.titleMedium)
   if(!saved){ saved=true; vm.saveResult("Kuis", settings.track, score, questions.size, "Jenis: $kind") }
   Button(onClick={ idx=0; chosen=null; score=0; saved=false; restart++ }){ Text("Ulangi Kuis") }; return@Column }
  val q=questions[idx]
  Text("Soal ${idx+1}/${questions.size} • Bagian: ${q.section}")
  Text(q.prompt, fontSize=24.sp, fontWeight=FontWeight.Bold)
  if(kind=="listening" || kind=="picture"){ Button(onClick={ tts.speak(q.speakText, settings.ttsSpeed) }){ Icon(Icons.Default.VolumeUp,null); Text("Dengarkan Kata (gambar-kata: dengarkan lalu pilih arti)") } }
  q.options.forEachIndexed{ i,opt -> val isCorrect = chosen!=null && i==q.correct; val isWrong = chosen==i && i!=q.correct
   OutlinedButton(onClick={ if(chosen==null){ chosen=i; if(i==q.correct) score++ } }, modifier=Modifier.fillMaxWidth(),
    colors=ButtonDefaults.outlinedButtonColors(containerColor=when{isCorrect->MaterialTheme.colorScheme.primaryContainer; isWrong->MaterialTheme.colorScheme.errorContainer; else->MaterialTheme.colorScheme.surface})){ Text(opt) } }
  if(chosen!=null){ Card(Modifier.fillMaxWidth()){ Column(Modifier.padding(12.dp)){ Text(if(chosen==q.correct) "Benar!" else "Belum tepat.", fontWeight=FontWeight.Bold); Text(q.explanation) } }
   Button(onClick={ idx++; chosen=null }){ Text(if(idx==questions.size-1) "Lihat Hasil" else "Soal Berikutnya") } }
 }
}

@Composable fun MockScreen(vm:AppViewModel){
 val settings by vm.settings.collectAsState(); val vocabAll by vm.vocabAll.collectAsState()
 val kanjiList = if(settings.track=="JFT") vm.kanjiJft.collectAsState().value else vm.kanjiJlpt.collectAsState().value
 val grammarList = if(settings.track=="JFT") vm.grammarJft.collectAsState().value else vm.grammarJlpt.collectAsState().value
 var variant by remember{ mutableStateOf(1) }; var started by remember{ mutableStateOf(false) }
 var idx by remember{ mutableStateOf(0) }; var chosen by remember{ mutableStateOf<Int?>(null) }
 var correctCount by remember{ mutableStateOf(0) }; var wrongBySection by remember{ mutableStateOf<Map<String,Int>>(emptyMap()) }; var wrongByWeak by remember{ mutableStateOf<Map<String,Int>>(emptyMap()) }
 var secondsLeft by remember{ mutableStateOf(3600) }; var saved by remember{ mutableStateOf(false) }
 val isJft = settings.track=="JFT"
 val questions = remember(variant, vocabAll.size, settings.track){
  val pool = vocabAll.filter{ it.track==settings.track }
  val vq = buildVocabQuestions(pool, 20, variant*101); val kq = buildKanjiQuestions(kanjiList, 10, variant*103)
  val gq = buildGrammarQuestions(grammarList, 10, variant*107); val lq = buildVocabQuestions(pool, 10, variant*109).map{ it.copy(section="Menyimak") }
  (vq+kq+gq+lq).take(50) }
 LaunchedEffect(started, idx){ if(started && idx<questions.size){ while(secondsLeft>0 && started){ delay(1000); secondsLeft-- } } }
 Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement=Arrangement.spacedBy(10.dp)){
  Text("Ujian Simulasi — ${settings.track}", style=MaterialTheme.typography.titleLarge)
  if(!started){
   Text(if(isJft) "JFT-Basic: 60 menit, ±50 soal, 4 bagian (Kosakata, Kanji, Tata Bahasa, Menyimak). Skor /250, lulus 200. Tersedia 3 varian simulasi penuh." else "JLPT per level: timer berjalan, skor per bagian ditampilkan di akhir.")
   LazyRow(horizontalArrangement=Arrangement.spacedBy(6.dp)){ items(listOf(1,2,3)){ v -> FilterChip(selected=variant==v, onClick={variant=v}, label={Text("Simulasi $v")}) } }
   Button(onClick={ started=true; idx=0; correctCount=0; wrongBySection=emptyMap(); wrongByWeak=emptyMap(); secondsLeft=if(isJft) 3600 else 2700; saved=false }){ Text("Mulai Ujian") }
   return@Column }
  if(questions.isEmpty()){ Text("Materi masih dimuat."); return@Column }
  if(idx>=questions.size || secondsLeft<=0){
   val scaled = if(isJft) correctCount*5 else correctCount*2
   val max = if(isJft) 250 else 100
   Text("Ujian selesai. Skor: $scaled / $max", style=MaterialTheme.typography.titleMedium)
   Text(if(isJft) (if(scaled>=200) "LULUS (batas 200)" else "Belum lulus (batas 200)") else (if(scaled>=60) "Di atas ambang latihan 60" else "Di bawah ambang latihan 60"))
   Text("Per bagian — kesalahan: ${wrongBySection.entries.joinToString{ "${it.key}: ${it.value}" }.ifBlank{ "tidak ada" }}")
   Text("Kelemahan ${if(isJft) "Can-do/deck" else "tata bahasa/bagian"}: ${wrongByWeak.entries.sortedByDescending{it.value}.take(5).joinToString{ "${it.key} (${it.value}x salah)" }.ifBlank{ "tidak ada" }}")
   if(!saved){ saved=true; vm.saveResult("Simulasi", settings.track, scaled, max, "Benar $correctCount/${questions.size}. Lemah: ${wrongByWeak.entries.sortedByDescending{it.value}.take(3).joinToString{it.key}}") }
   Button(onClick={ started=false }){ Text("Kembali") }; return@Column }
  val q=questions[idx]
  Text("Sisa waktu: ${secondsLeft/60} menit ${secondsLeft%60} detik • Soal ${idx+1}/${questions.size} • Bagian ${q.section}")
  LinearProgressIndicator(progress={ (idx+1).toFloat()/questions.size }, modifier=Modifier.fillMaxWidth())
  Text(q.prompt, fontSize=24.sp, fontWeight=FontWeight.Bold)
  q.options.forEachIndexed{ i,opt -> OutlinedButton(onClick={ if(chosen==null){ chosen=i; if(i==q.correct) correctCount++ else { wrongBySection=wrongBySection+(q.section to (wrongBySection[q.section]?:0)+1); wrongByWeak=wrongByWeak+(q.weakKey to (wrongByWeak[q.weakKey]?:0)+1) } } }, modifier=Modifier.fillMaxWidth()){ Text(opt) } }
  if(chosen!=null){ Text(q.explanation); Button(onClick={ idx++; chosen=null }){ Text("Berikutnya") } }
 }
}

@Composable fun SearchScreen(vm:AppViewModel){
 var q by remember{ mutableStateOf("") }
 val results by vm.search(q).collectAsState(initial=emptyList())
 Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement=Arrangement.spacedBy(8.dp)){
  Text("Pencarian Kosakata", style=MaterialTheme.typography.titleLarge)
  OutlinedTextField(value=q, onValueChange={q=it}, label={Text("Cari Jepang, kana, romaji, atau arti Indonesia")}, modifier=Modifier.fillMaxWidth())
  Text("${results.size} hasil")
  LazyColumn(verticalArrangement=Arrangement.spacedBy(6.dp)){ items(results.take(100)){ v -> Card(Modifier.fillMaxWidth()){ Column(Modifier.padding(12.dp)){
   Text("${v.japanese} (${v.kana})", fontWeight=FontWeight.Bold, fontSize=22.sp); Text("${v.romaji} — ${v.meaningId}"); Text("${v.track} • ${v.level} • Pelajaran ${v.lesson} • ${v.deck}") } } } }
 }
}

@Composable fun SettingsScreen(vm:AppViewModel){
 val settings by vm.settings.collectAsState(); val ctx=LocalContext.current
 var msg by remember{ mutableStateOf("") }
 val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")){ uri ->
  if(uri!=null){ kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.IO).launch { val json=vm.exportJson(); ctx.contentResolver.openOutputStream(uri)?.use{ it.write(json.toByteArray()) }; msg="Ekspor JSON selesai (${json.length} karakter)." } } }
 val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()){ uri ->
  if(uri!=null){ val text = ctx.contentResolver.openInputStream(uri)?.bufferedReader()?.readText() ?: ""; vm.importJson(text){ n -> msg="Impor selesai: $n kosakata ditambahkan/diperbarui. Format: array JSON objek vocab (japanese,kana,romaji,meaningId,deck,lesson,track,level)." } } }
 LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement=Arrangement.spacedBy(10.dp)){
  item{ Text("Pengaturan", style=MaterialTheme.typography.titleLarge) }
  item{ Row{ Column(Modifier.weight(1f)){ Text("Mode Gelap"); Text("Tampilan gelap bawaan, teks besar") }; Switch(checked=settings.darkMode, onCheckedChange={ v -> kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch{ vm.store.setDark(v) } }) } }
  item{ Row{ Column(Modifier.weight(1f)){ Text("Tampilkan Romaji") }; Switch(checked=settings.showRomaji, onCheckedChange={ v -> kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch{ vm.store.setRomaji(v) } }) } }
  item{ Row{ Column(Modifier.weight(1f)){ Text("Tampilkan Furigana (kana)") }; Switch(checked=settings.showFurigana, onCheckedChange={ v -> kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch{ vm.store.setFurigana(v) } }) } }
  item{ Text("Kecepatan TTS"); Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){ listOf(0.7f,1.0f).forEach{ s -> FilterChip(selected=settings.ttsSpeed==s, onClick={ kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch{ vm.store.setTts(s) } }, label={Text("${s}x")}) } } }
  item{ Text("Ukuran Sesi SRS"); Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){ listOf(10,20,50).forEach{ s -> FilterChip(selected=settings.sessionSize==s, onClick={ kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch{ vm.store.setSession(s) } }, label={Text("$s / sesi")}) } } }
  item{ Text("Target Harian (menit)"); Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){ listOf(5,10,20,30).forEach{ s -> FilterChip(selected=settings.dailyGoalMinutes==s, onClick={ kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.Main).launch{ vm.store.setGoal(s) } }, label={Text("$s menit")}) } } }
  item{ Text("Jalur Belajar"); Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){ listOf("JFT","JLPT").forEach{ t -> FilterChip(selected=settings.track==t, onClick={ vm.viewModelScopeLaunchTrack(t) }, label={Text(if(t=="JFT") "JFT-Basic (bawaan)" else "JLPT")}) } } }
  item{ Button(onClick={ exportLauncher.launch("jft-jlpt-export.json") }, modifier=Modifier.fillMaxWidth()){ Text("Ekspor JSON (SAF) — progres, SRS, hasil, kosakata") } }
  item{ Button(onClick={ importLauncher.launch(arrayOf("application/json","text/plain")) }, modifier=Modifier.fillMaxWidth()){ Text("Impor JSON (SAF) — kosakata JLPT N4-N1 / tambahan") } }
  if(msg.isNotBlank()) item{ Text(msg) }
  item{ Text("Pengingat harian dijadwalkan otomatis dengan WorkManager. Database Room tidak pernah dihapus saat update aplikasi — pembaruan memakai migrasi.") }
  item{ Text("Sumber struktur data: JMdict / KANJIDIC2 / KanjiVG (struktur terbuka), urutan tata bahasa ala Tae Kim, topik Irodori. Bukan daftar resmi JLPT/JFT.") }
 }
}

/**
 * Layar antrean SRS (perbaikan bug A5). Sebelumnya antrean jatuh tempo tidak dipakai layar
 * mana pun dan kartu kanji tidak bisa dinilai sama sekali. Sekarang antrean due untuk track
 * aktif (kosakata + kanji) disajikan per sesi sesuai ukuran sesi di Pengaturan, dan tombol
 * nilai menilai kartu yang benar-benar sedang ditampilkan lewat reviewCard.
 */
@Composable fun SrsReviewScreen(vm:AppViewModel, settings:Settings){
 val srsAll by vm.srsAll.collectAsState(); val vocabAll by vm.vocabAll.collectAsState()
 val kanjiJft by vm.kanjiJft.collectAsState(); val kanjiJlpt by vm.kanjiJlpt.collectAsState()
 var sessionKey by remember{ mutableStateOf(0) }
 var idx by remember{ mutableStateOf(0) }; var revealed by remember{ mutableStateOf(false) }
 // Umpan balik penilaian terakhir (review item 5): pengguna harus MELIHAT akibat tiap tombol.
 var lastMsg by remember{ mutableStateOf("") }
 val nowMs = System.currentTimeMillis()
 val totalDue = srsAll.count{ it.track==settings.track && it.dueEpoch<=nowMs }
 val reviewDue = srsAll.count{ it.track==settings.track && it.dueEpoch<=nowMs && it.reps>0 }
 val newDue = totalDue - reviewDue
 // Sesi adalah daftar yang bisa berubah: kartu "Lagi" ditambahkan kembali ke akhir sesi
 // sehingga muncul lagi di sesi yang sama, seperti SRS pada umumnya.
 var session by remember(sessionKey, settings.track, settings.sessionSize, srsAll.isNotEmpty()){
  mutableStateOf(
   if(srsAll.isEmpty()) emptyList()
   else {
    val due = srsAll.filter{ it.track==settings.track && it.dueEpoch<=System.currentTimeMillis() }
    // Kartu ulangan (sudah pernah dipelajari) didahulukan, baru kartu baru.
    (due.filter{ it.reps>0 }.sortedBy{ it.dueEpoch } + due.filter{ it.reps==0 }.sortedBy{ it.dueEpoch }).take(settings.sessionSize)
   })
 }
 fun gradeLabel(g:Grade) = when(g){ Grade.AGAIN->"Lagi"; Grade.HARD->"Sulit"; Grade.GOOD->"Baik"; Grade.EASY->"Mudah" }
 fun gradeCurrent(card:SrsCard, g:Grade){
  val label = Fsrs.previewLabel(card, g)
  vm.reviewCard(card, g)
  lastMsg = if(g==Grade.AGAIN) "Dinilai \"Lagi\" — kartu ini muncul lagi di akhir sesi ini (±$label)."
            else "Dinilai \"${gradeLabel(g)}\" — kartu ini muncul lagi dalam $label."
  if(g==Grade.AGAIN) session = session + card.copy(reps = card.reps + 1)
  idx++; revealed=false
 }
 Column(verticalArrangement=Arrangement.spacedBy(8.dp)){
  Text("SRS Jatuh Tempo — ${settings.track}", style=MaterialTheme.typography.titleMedium)
  Text("Jatuh tempo: $totalDue kartu (ulangan: $reviewDue • baru: $newDue) • Sesi ini: ${session.size} kartu")
  if(lastMsg.isNotBlank()) Card(Modifier.fillMaxWidth()){ Text(lastMsg, Modifier.padding(12.dp), fontWeight=FontWeight.Bold) }
  if(session.isEmpty()){
   Text("Tidak ada kartu yang jatuh tempo saat ini. Semua antrean sudah bersih — kembali lagi nanti.")
   Button(onClick={ sessionKey++; idx=0; revealed=false; lastMsg="" }){ Text("Periksa Lagi") }
   return@Column
  }
  if(idx>=session.size){
   Text("Sesi selesai! ${session.size} kartu sudah dinilai.", style=MaterialTheme.typography.titleMedium)
   Button(onClick={ sessionKey++; idx=0; revealed=false; lastMsg="" }){ Text("Mulai Sesi Baru") }
   return@Column
  }
  val card = session[idx]
  val vocab = if(card.itemType=="vocab") vocabAll.firstOrNull{ it.id==card.itemId } else null
  val kanji = if(card.itemType=="kanji") (kanjiJft+kanjiJlpt).firstOrNull{ it.id==card.itemId } else null
  Card(Modifier.fillMaxWidth().clickable{ revealed=!revealed }){ Column(Modifier.padding(20.dp), verticalArrangement=Arrangement.spacedBy(8.dp)){
   Text("Kartu ${idx+1}/${session.size} • ${if(card.itemType=="vocab") "Kosakata" else "Kanji"} • Diulang ${card.reps}x")
   if(card.itemType=="vocab" && vocab!=null){
    if(settings.showFurigana) Text(vocab.kana)
    Text(vocab.japanese, fontSize=44.sp, fontWeight=FontWeight.Bold)
    if(settings.showRomaji) Text(vocab.romaji)
    if(revealed){ Text(vocab.meaningId, fontSize=26.sp, fontWeight=FontWeight.Bold); Text("Contoh: ${vocab.exampleJp}"); Text(vocab.exampleId) }
   } else if(card.itemType=="kanji" && kanji!=null){
    Text(kanji.character, fontSize=64.sp, fontWeight=FontWeight.Bold)
    if(revealed){ Text("Arti: ${kanji.meaningId}", fontSize=24.sp, fontWeight=FontWeight.Bold); Text("On: ${kanji.onYomi} • Kun: ${kanji.kunYomi}"); Text("Contoh: ${kanji.examples}") }
   } else {
    Text("Kartu ini merujuk ke materi yang sudah tidak ada.")
   }
   if(!revealed) Text("Ketuk kartu untuk melihat jawaban")
  } }
  if(revealed || (vocab==null && kanji==null)){
   Text("Nilai ingatanmu — angka di bawah tombol adalah kapan kartu muncul lagi:")
   Row(horizontalArrangement=Arrangement.spacedBy(6.dp)){
    listOf(Grade.AGAIN, Grade.HARD, Grade.GOOD, Grade.EASY).forEach{ g ->
     Button(onClick={ gradeCurrent(card, g) }, modifier=Modifier.weight(1f), contentPadding=PaddingValues(horizontal=2.dp, vertical=8.dp)){
      Column(horizontalAlignment=androidx.compose.ui.Alignment.CenterHorizontally){
       Text(gradeLabel(g), fontSize=14.sp)
       Text(Fsrs.previewLabel(card, g), fontSize=10.sp)
      }
     }
    }
   }
  }
 }
}

/**
 * Penampil urutan goresan KanjiVG (perbaikan bug A8). Membaca berkas SVG KanjiVG asli yang
 * dibundel di assets, menggambar goresan satu per satu sesuai urutannya. Menggantikan teks
 * placeholder "Berkas SVG: ..." yang dulu ditampilkan mentah ke pengguna.
 */
@Composable fun KanjiStrokeViewer(sel:Kanji){
 val ctx = LocalContext.current
 var paths by remember(sel.id){ mutableStateOf<List<String>?>(null) }
 LaunchedEffect(sel.id){
  paths = withContext(Dispatchers.IO){
   val asset = KanjiSvg.assetPath(sel.character) ?: sel.svgData.takeIf{ it.endsWith(".svg") }
   if(asset==null) emptyList() else try {
    ctx.assets.open(asset).bufferedReader().readText().let{ KanjiSvg.strokePaths(it) }
   } catch(e: Exception){ emptyList() }
  }
 }
 val strokes = paths
 Column(verticalArrangement=Arrangement.spacedBy(6.dp)){
  Text("Urutan goresan (KanjiVG):", fontWeight=FontWeight.Bold)
  if(strokes==null){ Text("Memuat data goresan…"); return@Column }
  if(strokes.isEmpty()){
   Text("Data goresan tersedia untuk kanji tunggal. Untuk entri ini (${sel.character}), jumlah goresan menurut data: ${sel.strokeCount}.")
   return@Column
  }
  var shown by remember(sel.id){ mutableStateOf(strokes.size) }
  var playing by remember(sel.id){ mutableStateOf(false) }
  LaunchedEffect(playing){
   if(playing){ shown=0; while(shown<strokes.size){ delay(650); shown++ }; playing=false }
  }
  Text("Jumlah goresan: ${strokes.size} • Tampil: $shown")
  val lineColor = MaterialTheme.colorScheme.onSurface
  val accent = MaterialTheme.colorScheme.primary
  Canvas(Modifier.size(220.dp)){
   val s = size.width/109f
   withTransform({ scale(s, s, androidx.compose.ui.geometry.Offset.Zero) }){
    strokes.forEachIndexed{ i, d ->
     if(i<shown){
      val path = PathParser().parsePathString(d).toPath()
      drawPath(path, color = if(i==shown-1 && shown<strokes.size) accent else lineColor, style = Stroke(width=3.4f))
     }
    }
   }
  }
  // Tata letak dua baris (review item 8): tiga tombol sebaris membuat label "Putar Urutan"
  // patah vertikal di layar sempit. Sekarang Sebelumnya/Berikutnya berbagi baris dengan
  // lebar sama, dan Putar Urutan selebar layar di bawahnya.
  Row(horizontalArrangement=Arrangement.spacedBy(6.dp), modifier=Modifier.fillMaxWidth()){
   OutlinedButton(onClick={ if(shown>0) shown-- }, modifier=Modifier.weight(1f)){ Text("Sebelumnya", maxLines=1) }
   Button(onClick={ if(shown<strokes.size) shown++ }, modifier=Modifier.weight(1f)){ Text("Berikutnya", maxLines=1) }
  }
  Button(onClick={ playing=true }, modifier=Modifier.fillMaxWidth()){ Text("Putar Urutan", maxLines=1) }
 }
}
