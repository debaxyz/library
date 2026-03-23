package com.debaxyz.tense.activities

import android.os.Bundle
import androidx.compose.ui.Modifier
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize

import com.debaxyz.tense.ui.theme.ComposeEmptyActivityTheme
import com.debaxyz.tense.components.settingsScreen.SettingsScreen

class SecondActivity: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeEmptyActivityTheme {
                
                Surface(modifier = Modifier.fillMaxSize())
                 {
                    SettingsScreen(onNavigateBack = { finish() })
                }
            }
        }
    }
}