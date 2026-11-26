package com.musa.jftjapanese
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.musa.jftjapanese.ui.JftAppRoot
class MainActivity: ComponentActivity(){ override fun onCreate(b:Bundle?){ super.onCreate(b); setContent{ JftAppRoot() } } }
