package com.musa.jftjapanese
import android.app.Application
import android.util.Log
import androidx.work.Configuration
import com.musa.jftjapanese.data.AppDatabase
import com.musa.jftjapanese.data.Seeder
import com.musa.jftjapanese.worker.ReminderWorker
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * PENTING: AndroidManifest mematikan WorkManagerInitializer bawaan (tools:node="remove"),
 * jadi Application WAJIB implements Configuration.Provider seperti di bawah ini.
 * Tanpa ini, WorkManager.getInstance() melempar IllegalStateException
 * "WorkManager is not initialized properly" dan aplikasi force-close saat dibuka.
 */
class MusaApp : Application(), Configuration.Provider {
 override val workManagerConfiguration: Configuration
  get() = Configuration.Builder().setMinimumLoggingLevel(Log.INFO).build()

 override fun onCreate() {
  super.onCreate()
  val handler = CoroutineExceptionHandler { _, e -> Log.e("MusaApp", "Seeding gagal, aplikasi tetap jalan", e) }
  CoroutineScope(Dispatchers.IO + handler).launch {
   runCatching { Seeder.seedIfEmpty(AppDatabase.get(this@MusaApp)) }
    .onFailure { Log.e("MusaApp", "Seeder gagal", it) }
  }
  // Pengingat tidak boleh pernah menjatuhkan aplikasi.
  runCatching { ReminderWorker.schedule(this) }
   .onFailure { Log.e("MusaApp", "Jadwal pengingat gagal dipasang", it) }
 }
}
