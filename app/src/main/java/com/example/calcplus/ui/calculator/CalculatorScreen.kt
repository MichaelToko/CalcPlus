package com.example.calcplus.ui.calculator

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CalculatorScreen(
    modifier: Modifier = Modifier,
    viewModel: CalculatorViewModel = viewModel()
) {
    val etat by viewModel.uiState.collectAsStateWithLifecycle()

    CalculatorContent(
        expression = etat.ligneHaute,
        result = etat.ligneBasse,
        onKeyClick = { touche -> toEvent(touche)?.let { viewModel.onEvent(it) } },
        modifier = modifier
    )
}

fun toEvent(touche: String): CalculatorEvent? {
    return when (touche) {
        "AC" -> CalculatorEvent.ToutEffacer
        "⌫" -> CalculatorEvent.Effacer
        "," -> CalculatorEvent.Virgule
        "=" -> CalculatorEvent.Egal
        "+", "−", "×", "÷" -> CalculatorEvent.Operateur(touche)
        "H" -> null
        else -> if (touche.all { it.isDigit() }) CalculatorEvent.Chiffre(touche) else null
    }
}