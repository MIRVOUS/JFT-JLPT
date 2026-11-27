package com.musa.jftjapanese.data
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
class Repository(private val db: AppDatabase){
 val vocabAll: Flow<List<Vocab>> = db.vocab().all()
 fun vocab(track:String)=db.vocab().byTrack(track)
 fun kanji(track:String)=db.kanji().byTrack(track)
 fun grammar(track:String)=db.grammar().byTrack(track)
 fun dialogues(track:String)=db.dialogue().byTrack(track)
 fun dialoguesByKind(kind:String)=db.dialogue().byKind(kind)
 fun candos(track:String)=db.cando().byTrack(track)
 fun due(limit:Int)=db.srs().due(System.currentTimeMillis(),limit)
 val srsAll=db.srs().all(); val results=db.result().all()

 /**
  * Pencarian aman (perbaikan bug A6).
  * Dulu: teks mentah + "*" dikirim ke FTS MATCH — mengetik tanda kutip/kurung membuat
  * SQLiteException "malformed MATCH" (aplikasi bisa force-close), pencarian dua kata
  * selalu 0 hasil, dan potongan tengah kata Jepang tidak ketemu.
  * Sekarang: teks dipecah jadi token alfanumerik/huruf Jepang dan dicocokkan sebagai
  * substring biasa di memori (tanpa sintaks khusus yang bisa meledak), lalu diberi skor
  * per kata — lihat catatan review item 6 di dalam fungsi.
  */
 fun search(raw:String): Flow<List<Vocab>> {
  val tokens = tokenizeSearch(raw)
  if(tokens.isEmpty()) return flowOf(emptyList())
  // Perbaikan review item 6: versi sebelumnya mewajibkan SEMUA kata kueri cocok di dalam
  // SATU entri yang sama (AND), sehingga frasa alami seperti "air minum" menghasilkan
  // 0 hasil (「air」 ada di entri 水, 「minum」 ada di entri 飲む). Sekarang hasil diberi
  // skor: entri yang cocok dengan lebih banyak kata kueri tampil lebih dulu (kata di arti
  // Bahasa Indonesia berbobot paling besar), tetapi entri yang cocok sebagian tetap tampil.
  return db.vocab().all().map { list ->
   list.mapNotNull { v ->
    var score = 0
    for(t in tokens){
     score += when {
      v.meaningId.contains(t, ignoreCase = true) -> 3
      v.japanese.contains(t, ignoreCase = true) || v.kana.contains(t, ignoreCase = true) -> 2
      v.romaji.contains(t, ignoreCase = true) -> 1
      else -> 0
     }
    }
    if(score > 0) v to score else null
   }.sortedWith(compareByDescending<Pair<Vocab, Int>>{ it.second }.thenBy{ it.first.id }).map{ it.first }
  }
 }

 suspend fun updateSrs(c:SrsCard)=db.srs().update(c)
 suspend fun insertSrs(c:SrsCard): Long = db.srs().insert(c)
 suspend fun addResult(r:Result)=db.result().insert(r)
 suspend fun toggleCanDo(c:CanDo)=db.cando().update(c.copy(completed=!c.completed))

 companion object {
  /** Token pencarian: hanya huruf/angka (termasuk huruf Jepang) yang dipertahankan. */
  fun tokenizeSearch(raw:String): List<String> =
   raw.split(Regex("[^\\p{L}\\p{N}]+")).map{ it.trim() }.filter{ it.isNotEmpty() }
 }
}
// Import JSON memakai VocabDao.insertAll melalui AppViewModel (db langsung) agar skema impor tidak mengubah Repository.
