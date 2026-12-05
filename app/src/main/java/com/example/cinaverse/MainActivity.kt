package com.example.cinaverse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cinaverse.ui.theme.CinaVerseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CinaVerseTheme {   // حط اسم الثيم اللي في فولدر ui/theme
                CinaVerse()
            }
        }
    }
}

