package com.example.calcplus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.calcplus.ui.navigation.AppNavigation
import com.example.calcplus.ui.theme.CalcPlusTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalcPlusTheme {
                AppNavigation(modifier = Modifier.fillMaxSize())
            }
        }
    }
}
