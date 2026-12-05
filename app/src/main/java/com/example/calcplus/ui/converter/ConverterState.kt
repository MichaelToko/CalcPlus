package com.example.calcplus.ui.converter


import com.example.calcplus.logic.Devise
import com.example.calcplus.logic.FCFA_PAR_EUR
import com.example.calcplus.logic.FCFA_PAR_USD
import com.example.calcplus.logic.formater

enum class Sens { FCFA_VERS_DEVISE, DEVISE_VERS_FCFA }

data class ConverterUiState(
    val montant: String = "",
    val devise: Devise = Devise.EUR,
    val sens: Sens = Sens.FCFA_VERS_DEVISE,
    val resultat: String? = null,
    val montantInvalide: Boolean = false
) {
    val deviseDepart: Devise
        get() = if (sens == Sens.FCFA_VERS_DEVISE) Devise.FCFA else devise
    val deviseArrivee: Devise
        get() = if (sens == Sens.FCFA_VERS_DEVISE) devise else Devise.FCFA
    val taux: String
        get() = formater(if (devise == Devise.EUR) FCFA_PAR_EUR else FCFA_PAR_USD)
}

sealed interface ConverterEvent {
    data class MontantModifie(val texte: String) : ConverterEvent
    data class DeviseChoisie(val devise: Devise) : ConverterEvent
    data object Inverser : ConverterEvent
}