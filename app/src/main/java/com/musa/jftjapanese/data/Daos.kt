package com.musa.jftjapanese.data
import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Dao interface VocabDao {
 @Query("SELECT * FROM vocab WHERE track=:track ORDER BY lesson,id") fun byTrack(track:String): Flow<List<Vocab>>
 @Query("SELECT * FROM vocab ORDER BY id") fun all(): Flow<List<Vocab>>
 @Query("SELECT * FROM vocab WHERE id IN (SELECT rowid FROM vocab_fts WHERE vocab_fts MATCH :q)") fun search(q:String): Flow<List<Vocab>>
 // Pencarian LIKE (perbaikan bug A6): tidak bisa crash oleh sintaks FTS, mendukung potongan kata.
 @Query("SELECT * FROM vocab WHERE japanese LIKE '%'||:t||'%' OR kana LIKE '%'||:t||'%' OR romaji LIKE '%'||:t||'%' OR meaningId LIKE '%'||:t||'%' ORDER BY id") fun likeSearch(t:String): Flow<List<Vocab>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insertAll(items:List<Vocab>)
 @Query("SELECT COUNT(*) FROM vocab") suspend fun count(): Int
 @Query("SELECT * FROM vocab WHERE japanese LIKE '%'||:ch||'%' LIMIT 10") fun containing(ch:String): Flow<List<Vocab>>
}
@Dao interface KanjiDao {
 @Query("SELECT * FROM kanji WHERE track=:track ORDER BY lesson,id") fun byTrack(track:String): Flow<List<Kanji>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insertAll(items:List<Kanji>)
 @Query("SELECT COUNT(*) FROM kanji") suspend fun count(): Int
}
@Dao interface GrammarDao {
 @Query("SELECT * FROM grammar WHERE track=:track ORDER BY lesson,id") fun byTrack(track:String): Flow<List<Grammar>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insertAll(items:List<Grammar>)
 @Query("SELECT COUNT(*) FROM grammar") suspend fun count(): Int
}
@Dao interface DialogueDao {
 @Query("SELECT * FROM dialogue WHERE track=:track ORDER BY lesson,id") fun byTrack(track:String): Flow<List<Dialogue>>
 @Query("SELECT * FROM dialogue WHERE kind=:kind ORDER BY lesson,id") fun byKind(kind:String): Flow<List<Dialogue>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insertAll(items:List<Dialogue>)
 @Query("SELECT COUNT(*) FROM dialogue") suspend fun count(): Int
 @Query("SELECT COUNT(*) FROM dialogue WHERE track=:track AND kind=:kind") suspend fun countByTrackKind(track:String, kind:String): Int
 @Query("SELECT COUNT(*) FROM dialogue WHERE lines LIKE :pat") suspend fun countLike(pat:String): Int
 @Query("DELETE FROM dialogue") suspend fun deleteAll()
}
@Dao interface CanDoDao {
 @Query("SELECT * FROM cando WHERE track=:track ORDER BY lesson,id") fun byTrack(track:String): Flow<List<CanDo>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insertAll(items:List<CanDo>)
 @Update suspend fun update(item:CanDo)
 @Query("SELECT COUNT(*) FROM cando") suspend fun count(): Int
}
@Dao interface SrsDao {
 @Query("SELECT * FROM srs WHERE dueEpoch<=:now ORDER BY dueEpoch LIMIT :limit") fun due(now:Long, limit:Int): Flow<List<SrsCard>>
 @Query("SELECT * FROM srs ORDER BY id") fun all(): Flow<List<SrsCard>>
 @Insert(onConflict=OnConflictStrategy.REPLACE) suspend fun insertAll(items:List<SrsCard>)
 @Insert suspend fun insert(item:SrsCard): Long
 @Update suspend fun update(card:SrsCard)
 @Query("SELECT COUNT(*) FROM srs") suspend fun count(): Int
}
@Dao interface ResultDao {
 @Query("SELECT * FROM result ORDER BY dateEpoch DESC") fun all(): Flow<List<Result>>
 @Insert suspend fun insert(item:Result)
}
