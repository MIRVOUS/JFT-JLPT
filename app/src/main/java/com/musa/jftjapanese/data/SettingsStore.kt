package com.musa.jftjapanese.data
import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
val Context.dataStore by preferencesDataStore(name="settings")
data class Settings(val track:String="JFT", val showRomaji:Boolean=true, val showFurigana:Boolean=true,
 val ttsSpeed:Float=1.0f, val dailyGoalMinutes:Int=10, val sessionSize:Int=20, val streak:Int=0, val lastStudyDay:Long=0, val darkMode:Boolean=true,
 // Posisi belajar (perbaikan review item 4): mode Belajar + deck/level/indeks kartu disimpan
 // persisten agar tidak hilang saat pindah tab atau aplikasi ditutup.
 val learnMode:String="FLASH", val flashDeck:String="", val flashLevel:String="", val flashIdx:Int=0)
class SettingsStore(private val ctx: Context){
 private val T=stringPreferencesKey("track"); private val R=booleanPreferencesKey("romaji"); private val F=booleanPreferencesKey("furigana")
 private val S=floatPreferencesKey("tts"); private val G=intPreferencesKey("goal"); private val Z=intPreferencesKey("session")
 private val ST=intPreferencesKey("streak"); private val LD=longPreferencesKey("last_day"); private val D=booleanPreferencesKey("dark")
 private val LM=stringPreferencesKey("learn_mode"); private val FD=stringPreferencesKey("flash_deck")
 private val FL=stringPreferencesKey("flash_level"); private val FI=intPreferencesKey("flash_idx")
 val flow: Flow<Settings> = ctx.dataStore.data.map{ p-> Settings(p[T]?:"JFT", p[R]?:true, p[F]?:true, p[S]?:1.0f, p[G]?:10, p[Z]?:20, p[ST]?:0, p[LD]?:0, p[D]?:true, p[LM]?:"FLASH", p[FD]?:"", p[FL]?:"", p[FI]?:0) }
 suspend fun setLearnMode(v:String){ ctx.dataStore.edit{ it[LM]=v } }
 suspend fun setFlash(deck:String, level:String, idx:Int){ ctx.dataStore.edit{ it[FD]=deck; it[FL]=level; it[FI]=idx } }
 suspend fun setTrack(v:String){ ctx.dataStore.edit{ it[T]=v } }
 suspend fun setRomaji(v:Boolean){ ctx.dataStore.edit{ it[R]=v } }
 suspend fun setFurigana(v:Boolean){ ctx.dataStore.edit{ it[F]=v } }
 suspend fun setTts(v:Float){ ctx.dataStore.edit{ it[S]=v } }
 suspend fun setGoal(v:Int){ ctx.dataStore.edit{ it[G]=v } }
 suspend fun setSession(v:Int){ ctx.dataStore.edit{ it[Z]=v } }
 suspend fun setDark(v:Boolean){ ctx.dataStore.edit{ it[D]=v } }
 suspend fun touchStreak(){ val today=System.currentTimeMillis()/86400000; ctx.dataStore.edit{ p-> val last=p[LD]?:0; if(last!=today){ p[ST]= if(last==today-1) (p[ST]?:0)+1 else 1; p[LD]=today } } }
}
