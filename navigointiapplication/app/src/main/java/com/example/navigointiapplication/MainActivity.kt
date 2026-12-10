package com.example.navigointiapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.navigointiapplication.ui.screens.ScaffoldApp
import com.example.navigointiapplication.ui.theme.NavigointiApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigointiApplicationTheme {
                ScaffoldApp()
            }
        }
    }
}
