package com.uvg.campuscircular

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.uvg.campuscircular.ui.screens.CampusCircularScreen
import com.uvg.campuscircular.ui.theme.CampusCircularTheme

/** Punto de entrada de la aplicación: coloca la interfaz con setContent. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CampusCircularTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CampusCircularScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
