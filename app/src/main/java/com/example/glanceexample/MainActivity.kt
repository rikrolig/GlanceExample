package com.example.glanceexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.glanceexample.ui.theme.GlanceExampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GlanceExampleTheme {
                // Оставляем просто пустой экран (Scaffold)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Здесь ничего нет, так как вся логика в виджете
                }
            }
        }
    }
}