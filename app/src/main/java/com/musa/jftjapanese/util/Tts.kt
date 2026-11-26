package com.musa.jftjapanese.util
import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale
class TtsManager(ctx: Context){
 private var tts: TextToSpeech? = null; var ready=false
 init { tts = TextToSpeech(ctx){ if(it==TextToSpeech.SUCCESS){ tts?.language=Locale.JAPAN; ready=true } } }
 fun speak(text:String, speed:Float){ tts?.setSpeechRate(speed); tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "utt") }
 fun stop(){ tts?.stop() }
 fun shutdown(){ tts?.shutdown() }
}
