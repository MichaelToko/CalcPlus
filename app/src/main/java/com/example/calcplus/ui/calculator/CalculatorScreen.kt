package com.example.calcplus.ui.calculator

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calcplus.R

@Composable
fun CalculatorScreen(
    onOpenHistory: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CalculatorViewModel = viewModel()
) {
    val etat by viewModel.uiState.collectAsStateWithLifecycle()

    CalculatorContent(
        expression = etat.ligneHaute,
        result = etat.ligneBasse,
        errorMessage = etat.erreur?.let { stringResource(messageErreur(it)) },
        onKeyClick = { touche ->
            if (touche == "H") {
                onOpenHistory()
            } else {
                toEvent(touche)?.let { viewModel.onEvent(it) }
            }
        },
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
@StringRes
fun messageErreur(erreur: ErreurCalcul): Int {
    return when (erreur) {
        ErreurCalcul.DIVISION_PAR_ZERO -> R.string.erreur_division_par_zero
        ErreurCalcul.SAISIE_VIDE -> R.string.erreur_saisie_vide
        ErreurCalcul.SAISIE_INCOMPLETE -> R.string.erreur_saisie_incomplete
        ErreurCalcul.OPERATEUR_DOUBLE -> R.string.erreur_operateur_double
        ErreurCalcul.NOMBRE_INVALIDE -> R.string.erreur_nombre_invalide
    }
}