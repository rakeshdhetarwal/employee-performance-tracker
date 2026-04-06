package com.example.smartemployee_tracker // Apna exact package name check kar lena

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier

// Niche wali dono lines me dhyaan dena ki package name sahi ho
import com.example.smartemployee_tracker.ui.theme.EPTTheme
import com.example.smartemployee_tracker.ui.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // EPTTheme aapke colors aur styling apply karega
            EPTTheme {
                // Surface app ka background set karta hai
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Yahan se aapka Navigation (Login -> Dashboard) start hoga
                    AppNavigation()
                }
            }
        }
    }
}