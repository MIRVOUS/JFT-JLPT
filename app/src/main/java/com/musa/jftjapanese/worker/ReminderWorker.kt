package com.musa.jftjapanese.worker
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.work.*
import com.musa.jftjapanese.MainActivity
import java.util.Calendar
import java.util.concurrent.TimeUnit

class ReminderWorker(ctx:Context, params:WorkerParameters): Worker(ctx,params){
 override fun doWork(): Result {
  val nm=applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
  nm.createNotificationChannel(NotificationChannel("reminder","Pengingat Belajar",NotificationManager.IMPORTANCE_DEFAULT))
  // Perbaikan bug A7: notifikasi sekarang bisa diketuk dan membuka aplikasi.
  val openApp = Intent(applicationContext, MainActivity::class.java).apply {
   flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
  }
  val pending = PendingIntent.getActivity(applicationContext, 0, openApp,
   PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
  val n=NotificationCompat.Builder(applicationContext,"reminder").setSmallIcon(android.R.drawable.ic_dialog_info)
   .setContentTitle("Waktunya belajar bahasa Jepang").setContentText("Selesaikan antrean SRS dan target harianmu hari ini.")
   .setContentIntent(pending).setAutoCancel(true).build()
  nm.notify(1001,n); return Result.success()
 }
 companion object {
  /** Delay awal sampai pukul 19:00 lokal berikutnya, agar pengingat datang di jam yang wajar. */
  fun delayUntilEvening(now: Calendar = Calendar.getInstance()): Long {
   val target = now.clone() as Calendar
   target.set(Calendar.HOUR_OF_DAY, 19); target.set(Calendar.MINUTE, 0); target.set(Calendar.SECOND, 0); target.set(Calendar.MILLISECOND, 0)
   if(!target.after(now)) target.add(Calendar.DAY_OF_YEAR, 1)
   return target.timeInMillis - now.timeInMillis
  }
  fun schedule(ctx:Context){
   val req=PeriodicWorkRequestBuilder<ReminderWorker>(1,TimeUnit.DAYS)
    .setInitialDelay(delayUntilEvening(), TimeUnit.MILLISECONDS).build()
   // UPDATE (bukan KEEP) supaya jadwal baru juga berlaku untuk instalasi lama.
   WorkManager.getInstance(ctx).enqueueUniquePeriodicWork("daily_reminder",ExistingPeriodicWorkPolicy.UPDATE,req)
  }
 }
}
