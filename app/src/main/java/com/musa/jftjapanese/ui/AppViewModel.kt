package com.musa.jftjapanese.ui
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.musa.jftjapanese.data.*
import com.musa.jftjapanese.util.Fsrs
import com.musa.jftjapanese.util.Grade
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.json.JSONArray
class AppViewModel(app: Application): AndroidViewModel(app){
 private val db = AppDatabase.get(app)
 val repo = Repository(db)
 val store = SettingsStore(app)
 val settings: StateFlow<Settings> = store.flow.stateIn(viewModelScope, SharingStarted.Eagerly, Settings())
 val vocabAll: StateFlow<List<Vocab>> = repo.vocabAll.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val kanjiJft: StateFlow<List<Kanji>> = repo.kanji("JFT").stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val kanjiJlpt: StateFlow<List<Kanji>> = repo.kanji("JLPT").stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val grammarJft: StateFlow<List<Grammar>> = repo.grammar("JFT").stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val grammarJlpt: StateFlow<List<Grammar>> = repo.grammar("JLPT").stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val dialoguesJft: StateFlow<List<Dialogue>> = repo.dialogues("JFT").stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val dialoguesJlpt: StateFlow<List<Dialogue>> = repo.dialogues("JLPT").stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val candosJft: StateFlow<List<CanDo>> = repo.candos("JFT").stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val candosJlpt: StateFlow<List<CanDo>> = repo.candos("JLPT").stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val srsAll: StateFlow<List<SrsCard>> = repo.srsAll.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 val results: StateFlow<List<Result>> = repo.results.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
 fun dueCount(now:Long=System.currentTimeMillis()) = srsAll.value.count{ it.dueEpoch<=now }
 fun reviewVocab(v: Vocab, grade: Grade){ viewModelScope.launch {
  // Perbaikan bug A4: nilai kartu SRS milik kosakata yang benar-benar sedang ditampilkan
  // (itemId == id kosakata itu), bukan kartu pertama yang belum direview.
  // Jika kartu belum ada (mis. kosakata hasil impor), buat kartunya lebih dulu.
  val existing = srsAll.value.firstOrNull{ it.itemType=="vocab" && it.itemId==v.id }
  val card = existing ?: run {
   val newId = repo.insertSrs(SrsCard(itemType="vocab", itemId=v.id, track=v.track, dueEpoch=System.currentTimeMillis()))
   SrsCard(id=newId.toInt(), itemType="vocab", itemId=v.id, track=v.track)
  }
  repo.updateSrs(Fsrs.review(card.copy(), grade)); store.touchStreak()
 } }
 fun reviewCard(card:SrsCard, grade:Grade){ viewModelScope.launch { repo.updateSrs(Fsrs.review(card.copy(), grade)); store.touchStreak() } }
 fun saveResult(type:String, track:String, score:Int, max:Int, detail:String){ viewModelScope.launch { repo.addResult(Result(type=type,track=track,score=score,maxScore=max,detail=detail)); store.touchStreak() } }
 fun toggleCanDo(c:CanDo){ viewModelScope.launch { repo.toggleCanDo(c) } }
 fun search(q:String): Flow<List<Vocab>> = if(q.isBlank()) flowOf(emptyList()) else repo.search(q)
 suspend fun exportJson(): String {
  val arr = JSONArray()
  results.value.forEach { r -> arr.put(org.json.JSONObject().put("type","result").put("kind",r.type).put("track",r.track).put("score",r.score).put("maxScore",r.maxScore).put("date",r.dateEpoch).put("detail",r.detail)) }
  srsAll.value.forEach { s -> arr.put(org.json.JSONObject().put("type","srs").put("itemType",s.itemType).put("itemId",s.itemId).put("track",s.track).put("stability",s.stability).put("difficulty",s.difficulty).put("due",s.dueEpoch).put("reps",s.reps).put("lapses",s.lapses)) }
  vocabAll.value.forEach { v -> arr.put(org.json.JSONObject().put("type","vocab").put("japanese",v.japanese).put("kana",v.kana).put("romaji",v.romaji).put("meaningId",v.meaningId).put("deck",v.deck).put("lesson",v.lesson).put("track",v.track).put("level",v.level)) }
  return arr.toString(2)
 }
 fun importJson(text:String, onDone:(Int)->Unit){ viewModelScope.launch {
  var n=0; try { val arr=JSONArray(text); val items=mutableListOf<Vocab>()
   for(i in 0 until arr.length()){ val o=arr.getJSONObject(i); if(o.optString("type","vocab")=="vocab" && o.has("japanese")){
    items += Vocab(track=o.optString("track","JFT"), level=o.optString("level","A1"), lesson=o.optInt("lesson",1), deck=o.optString("deck","People/Interaction"),
     japanese=o.getString("japanese"), kana=o.optString("kana",""), romaji=o.optString("romaji",""), meaningId=o.optString("meaningId","")) ; n++ } }
   if(items.isNotEmpty()) db.vocab().insertAll(items)
  } catch(e: Exception){ }
  onDone(n)
 } }
}
