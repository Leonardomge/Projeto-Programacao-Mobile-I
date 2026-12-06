package com.example.projetoprogramacaomobilei

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.projetoprogramacaomobilei.navigation.AppNavigation
import com.example.projetoprogramacaomobilei.ui.theme.UniverseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT), navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        val repository = (application as UniverseApplication).repository
        setContent { UniverseTheme { AppNavigation(repository) } }
    }
}
