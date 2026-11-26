package com.musa.jftjapanese
import android.app.Application
import com.musa.jftjapanese.data.AppDatabase
import com.musa.jftjapanese.data.Seeder
import com.musa.jftjapanese.worker.ReminderWorker
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
class MusaApp: Application(){
 override fun onCreate(){ super.onCreate()
  CoroutineScope(Dispatchers.IO).launch { Seeder.seedIfEmpty(AppDatabase.get(this@MusaApp)) }
  ReminderWorker.schedule(this)
 }
}
