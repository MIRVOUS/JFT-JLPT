package com.musa.jftjapanese
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.musa.jftjapanese.ui.JftAppRoot

class MainActivity: ComponentActivity(){
 override fun onCreate(b:Bundle?){
  super.onCreate(b)
  // Perbaikan bug A7: izin notifikasi WAJIB diminta saat runtime di Android 13+ (API 33).
  // Tanpa ini pengingat harian tidak pernah tampil walau izinnya ada di manifest.
  if(Build.VERSION.SDK_INT >= 33 &&
   ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED){
   ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1001)
  }
  setContent{ JftAppRoot() }
 }
}
