package com.musa.jftjapanese.worker
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.*
import java.util.concurrent.TimeUnit
class ReminderWorker(ctx:Context, params:WorkerParameters): Worker(ctx,params){
 override fun doWork(): Result {
  val nm=applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
  nm.createNotificationChannel(NotificationChannel("reminder","Pengingat Belajar",NotificationManager.IMPORTANCE_DEFAULT))
  val n=NotificationCompat.Builder(applicationContext,"reminder").setSmallIcon(android.R.drawable.ic_dialog_info)
   .setContentTitle("Waktunya belajar bahasa Jepang").setContentText("Selesaikan antrean SRS dan target harianmu hari ini.").build()
  nm.notify(1001,n); return Result.success()
 }
 companion object { fun schedule(ctx:Context){
  val req=PeriodicWorkRequestBuilder<ReminderWorker>(1,TimeUnit.DAYS).build()
  WorkManager.getInstance(ctx).enqueueUniquePeriodicWork("daily_reminder",ExistingPeriodicWorkPolicy.KEEP,req)
 } }
}
