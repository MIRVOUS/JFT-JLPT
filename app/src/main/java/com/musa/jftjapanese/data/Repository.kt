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
  * Sekarang: teks dipecah jadi token alfanumerik/huruf Jepang, token pertama dipakai
  * untuk kueri LIKE (substring, tanpa sintaks khusus yang bisa meledak), token sisanya
  * wajib ikut cocok di salah satu field (logika AND antar kata).
  */
 fun search(raw:String): Flow<List<Vocab>> {
  val tokens = tokenizeSearch(raw)
  if(tokens.isEmpty()) return flowOf(emptyList())
  val first = tokens.first()
  val rest = tokens.drop(1)
  if(rest.isEmpty()) return db.vocab().likeSearch(first)
  return db.vocab().likeSearch(first).map { list ->
   list.filter { v ->
    val fields = listOf(v.japanese, v.kana, v.romaji, v.meaningId)
    rest.all { t -> fields.any { f -> f.contains(t, ignoreCase = true) } }
   }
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
