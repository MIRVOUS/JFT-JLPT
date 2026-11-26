package com.musa.jftjapanese.data
import kotlinx.coroutines.flow.Flow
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
 fun search(q:String)=db.vocab().search(q)
 suspend fun updateSrs(c:SrsCard)=db.srs().update(c)
 suspend fun addResult(r:Result)=db.result().insert(r)
 suspend fun toggleCanDo(c:CanDo)=db.cando().update(c.copy(completed=!c.completed))
}
// Import JSON memakai VocabDao.insertAll melalui AppViewModel (db langsung) agar skema impor tidak mengubah Repository.
