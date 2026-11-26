package com.musa.jftjapanese.data
import androidx.room.*

@Entity(tableName="vocab")
data class Vocab(@PrimaryKey(autoGenerate=true) val id: Int=0, val track:String, val level:String, val lesson:Int, val deck:String,
 val japanese:String, val kana:String, val romaji:String, val meaningId:String, val exampleJp:String="", val exampleRomaji:String="", val exampleId:String="")
@Entity(tableName="vocab_fts", indices=[]) @Fts4(contentEntity=Vocab::class)
data class VocabFts(val japanese:String, val kana:String, val romaji:String, val meaningId:String)
@Entity(tableName="kanji")
data class Kanji(@PrimaryKey(autoGenerate=true) val id:Int=0, val track:String, val level:String, val lesson:Int,
 val character:String, val meaningId:String, val onYomi:String, val kunYomi:String, val radicals:String, val strokeCount:Int,
 val strokeOrder:String="", val svgData:String="", val examples:String="")
@Entity(tableName="grammar")
data class Grammar(@PrimaryKey(autoGenerate=true) val id:Int=0, val track:String, val level:String, val lesson:Int,
 val pattern:String, val formula:String, val exampleJp:String, val exampleRomaji:String, val exampleId:String, val commonMistake:String)
@Entity(tableName="dialogue")
data class Dialogue(@PrimaryKey(autoGenerate=true) val id:Int=0, val track:String, val level:String, val lesson:Int,
 val kind:String, val title:String, val canDo:String, val lines:String) // lines: Pembicara|Jepang|Romaji|Indonesia per baris
@Entity(tableName="cando")
data class CanDo(@PrimaryKey(autoGenerate=true) val id:Int=0, val track:String, val level:String, val lesson:Int,
 val category:String, val titleJp:String, val titleId:String, val statementId:String, val completed:Boolean=false)
@Entity(tableName="srs")
data class SrsCard(@PrimaryKey(autoGenerate=true) val id:Int=0, val itemType:String, val itemId:Int, val track:String,
 var stability:Double=1.0, var difficulty:Double=5.0, var dueEpoch:Long=System.currentTimeMillis(), var reps:Int=0, var lapses:Int=0, var state:String="new")
@Entity(tableName="result")
data class Result(@PrimaryKey(autoGenerate=true) val id:Int=0, val type:String, val track:String, val score:Int, val maxScore:Int,
 val dateEpoch:Long=System.currentTimeMillis(), val detail:String="")
