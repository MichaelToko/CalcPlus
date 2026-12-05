package com.example.calcplus.ui.calculator

import androidx.lifecycle.ViewModel
import com.example.calcplus.logic.ResultatCalcul
import com.example.calcplus.logic.evaluer
import com.example.calcplus.logic.formater
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalculatorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun onEvent(event: CalculatorEvent) {
        _uiState.update { etat ->
            when (event) {
                is CalculatorEvent.Chiffre -> ajouterChiffre(etat, event.valeur)
                is CalculatorEvent.Operateur -> ajouterOperateur(etat, event.symbole)
                CalculatorEvent.Virgule -> ajouterVirgule(etat)
                CalculatorEvent.Effacer -> effacer(etat)
                CalculatorEvent.ToutEffacer -> CalculatorUiState(historique = etat.historique)
                CalculatorEvent.Egal -> valider(etat)
                is CalculatorEvent.SupprimerEntree -> etat.copy(historique = etat.historique.supprimer(event.id))
                CalculatorEvent.ViderHistorique -> etat.copy(historique = etat.historique.effacerTout())
                is CalculatorEvent.ReutiliserEntree -> reutiliser(etat, event.id)
            }
        }
    }
}

private val OPERATEURS = setOf('+', '−', '×', '÷')

private fun ajouterChiffre(etat: CalculatorUiState, chiffre: String): CalculatorUiState {
    val base = if (etat.resultat != null) "" else etat.saisie
    return etat.copy(saisie = base + chiffre, resultat = null, erreur = null)
}

private fun ajouterOperateur(etat: CalculatorUiState, symbole: String): CalculatorUiState {
    val base = etat.resultat ?: etat.saisie
    if (base.isEmpty()) {
        // Seul « − » peut commencer une saisie (nombre négatif)
        return if (symbole == "−") etat.copy(saisie = "−", resultat = null, erreur = null) else etat
    }
    // Un « − » seul attend un chiffre : on ignore tout autre opérateur
    if (base == "−") return etat
    val sansOperateurFinal = if (base.last() in OPERATEURS) base.dropLast(1) else base
    return etat.copy(saisie = sansOperateurFinal + symbole, resultat = null, erreur = null)
}

private fun ajouterVirgule(etat: CalculatorUiState): CalculatorUiState {
    val base = if (etat.resultat != null) "" else etat.saisie
    val nombreCourant = base.takeLastWhile { it !in OPERATEURS }
    if (nombreCourant.contains(',')) return etat
    val ajout = if (nombreCourant.isEmpty()) "0," else ","
    return etat.copy(saisie = base + ajout, resultat = null, erreur = null)
}

private fun effacer(etat: CalculatorUiState): CalculatorUiState {
    return etat.copy(saisie = etat.saisie.dropLast(1), resultat = null, erreur = null)
}

private fun valider(etat: CalculatorUiState): CalculatorUiState {
    if (etat.resultat != null) return etat
    return when (val r = evaluer(etat.saisie)) {
        is ResultatCalcul.Succes -> etat.copy(
            resultat = formater(r.valeur),
            erreur = null,
            historique = etat.historique.ajouter(etat.saisie, r.valeur)
        )
        ResultatCalcul.DivisionParZero -> etat.copy(erreur = ErreurCalcul.DIVISION_PAR_ZERO)
        ResultatCalcul.SaisieVide -> etat.copy(erreur = ErreurCalcul.SAISIE_VIDE)
        ResultatCalcul.SaisieIncomplete -> etat.copy(erreur = ErreurCalcul.SAISIE_INCOMPLETE)
        ResultatCalcul.OperateurDouble -> etat.copy(erreur = ErreurCalcul.OPERATEUR_DOUBLE)
        ResultatCalcul.NombreInvalide -> etat.copy(erreur = ErreurCalcul.NOMBRE_INVALIDE)
    }
}

private fun reutiliser(etat: CalculatorUiState, id: Long): CalculatorUiState {
    val entree = etat.historique.trouver(id) ?: return etat
    return CalculatorUiState(saisie = formater(entree.resultat), historique = etat.historique)
}