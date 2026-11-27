package com.musa.jftjapanese.util
import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import java.util.Locale

/**
 * TTS ja-JP.
 * Perbaikan bug A3: pemutaran dialog dulu memanggil speak() (QUEUE_FLUSH) untuk setiap baris,
 * sehingga setiap baris membuang baris sebelumnya dan hanya baris terakhir yang terdengar.
 * Sekarang dialog diputar sebagai antrean (baris pertama FLUSH, sisanya QUEUE_ADD dengan id unik).
 * Ucapan yang diminta sebelum mesin TTS siap ditahan dulu, lalu diputar saat onInit selesai.
 */
class TtsManager(ctx: Context){
 private var tts: TextToSpeech? = null
 var ready = false
  private set
 private val pending = mutableListOf<Pair<String, Float>>()
 private var uttSeq = 0
 // Perbaikan review item 3: pada banyak perangkat, ucapan PERTAMA setelah mesin TTS menyala
 // kehilangan awalnya (jalur audio belum siap) — kata pendek seperti わたし tinggal "shi".
 // Karena itu ucapan pertama selalu didahului ucapan senyap singkat untuk memanaskan jalur
 // audio; ucapan aslinya mengantre tepat sesudahnya sehingga awalnya tidak terpotong.
 private var warmedUp = false

 init {
  tts = TextToSpeech(ctx){ status ->
   if(status == TextToSpeech.SUCCESS){
    tts?.language = Locale.JAPAN
    ready = true
    // Panaskan mesin sejak awal, sebelum pengguna menekan tombol apa pun.
    tts?.playSilentUtterance(200, TextToSpeech.QUEUE_FLUSH, "warmup_init")
    val queued = pending.toList(); pending.clear()
    queued.forEachIndexed { i, (text, speed) -> enqueue(text, speed, i == 0) }
   }
  }
 }

 private fun enqueue(text: String, speed: Float, flush: Boolean){
  val engine = tts ?: return
  engine.setSpeechRate(speed)
  if(!warmedUp){
   warmedUp = true
   engine.playSilentUtterance(250, TextToSpeech.QUEUE_FLUSH, "warmup")
   engine.speak(text, TextToSpeech.QUEUE_ADD, Bundle(), "utt_${uttSeq++}")
   return
  }
  val mode = if(flush) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
  engine.speak(text, mode, Bundle(), "utt_${uttSeq++}")
 }

 /** Ucapkan satu kata/kalimat (membuang antrean lama). */
 fun speak(text: String, speed: Float){
  if(!ready){ pending.clear(); pending += text to speed; return }
  enqueue(text, speed, flush = true)
 }

 /** Ucapkan banyak baris berurutan sebagai satu antrean (untuk dialog/bacaan/menyimak). */
 fun speakLines(lines: List<String>, speed: Float){
  val clean = lines.map{ it.trim() }.filter{ it.isNotBlank() }
  if(clean.isEmpty()) return
  if(!ready){ pending.clear(); pending += clean.map{ it to speed }; return }
  clean.forEachIndexed { i, line -> enqueue(line, speed, flush = i == 0) }
 }

 fun stop(){ tts?.stop() }
 fun shutdown(){ pending.clear(); tts?.shutdown() }
}
