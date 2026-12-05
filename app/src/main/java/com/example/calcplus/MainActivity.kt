package com.example.calcplus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
//import androidx.compose.ui.tooling.preview.Preview
//import com.example.calcplus.ui.calculator.CalculatorContent
import com.example.calcplus.ui.calculator.CalculatorScreen
import com.example.calcplus.ui.converter.ConverterScreen
import com.example.calcplus.ui.theme.CalcPlusTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        /*setContent {
            CalcPlusTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalculatorScreen(modifier = Modifier.padding(innerPadding))
                    /*CalculatorContent(
                        expression = "125×4÷8",
                        result = "62,5",
                        onKeyClick = {},
                        modifier = Modifier.padding(innerPadding)
                    )*/
                }
            }
        }*/
        setContent {
            CalcPlusTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ConverterScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
