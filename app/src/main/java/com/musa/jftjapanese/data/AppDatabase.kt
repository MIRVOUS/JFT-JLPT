package com.musa.jftjapanese.data
import android.content.Context
import androidx.room.*
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities=[Vocab::class,VocabFts::class,Kanji::class,Grammar::class,Dialogue::class,CanDo::class,SrsCard::class,Result::class],
 version=1, exportSchema=false)
abstract class AppDatabase: RoomDatabase() {
 abstract fun vocab(): VocabDao; abstract fun kanji(): KanjiDao; abstract fun grammar(): GrammarDao
 abstract fun dialogue(): DialogueDao; abstract fun cando(): CanDoDao; abstract fun srs(): SrsDao; abstract fun result(): ResultDao
 companion object {
  // UPDATE-SAFE: never use fallbackToDestructiveMigration. Add a Migration for every future version bump.
  val MIGRATION_1_2 = object: Migration(1,2){ override fun migrate(db: SupportSQLiteDatabase){} }
  @Volatile private var INSTANCE: AppDatabase? = null
  fun get(ctx: Context): AppDatabase = INSTANCE ?: synchronized(this){
   INSTANCE ?: Room.databaseBuilder(ctx.applicationContext, AppDatabase::class.java, "jft_japanese.db")
    .addMigrations(MIGRATION_1_2).build().also{ INSTANCE=it }
  }
 }
}
