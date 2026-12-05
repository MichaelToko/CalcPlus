package com.example.calcplus.ui.calculator

import com.example.calcplus.logic.Historique

enum class ErreurCalcul {
    DIVISION_PAR_ZERO, SAISIE_VIDE, SAISIE_INCOMPLETE, OPERATEUR_DOUBLE, NOMBRE_INVALIDE
}

data class CalculatorUiState(
    val saisie: String = "",
    val resultat: String? = null,
    val erreur: ErreurCalcul? = null,
    val historique: Historique = Historique()
) {
    val ligneHaute: String get() = if (resultat != null) saisie else ""
    val ligneBasse: String get() = resultat ?: saisie.ifEmpty { "0" }
}

sealed interface CalculatorEvent {
    data class Chiffre(val valeur: String) : CalculatorEvent
    data class Operateur(val symbole: String) : CalculatorEvent
    data object Virgule : CalculatorEvent
    data object Effacer : CalculatorEvent
    data object ToutEffacer : CalculatorEvent
    data object Egal : CalculatorEvent
    data class SupprimerEntree(val id: Long) : CalculatorEvent
    data object ViderHistorique : CalculatorEvent
    data class ReutiliserEntree(val id: Long) : CalculatorEvent
}