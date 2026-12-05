package com.example.calcplus.ui.converter


import androidx.lifecycle.ViewModel
import com.example.calcplus.logic.Devise
import com.example.calcplus.logic.convertirDevise
import com.example.calcplus.logic.formaterDevise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ConverterViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ConverterUiState())
    val uiState: StateFlow<ConverterUiState> = _uiState.asStateFlow()

    fun onEvent(event: ConverterEvent) {
        _uiState.update { etat ->
            when (event) {
                is ConverterEvent.MontantModifie -> recalculer(etat.copy(montant = event.texte))
                is ConverterEvent.DeviseChoisie -> recalculer(etat.copy(devise = event.devise))
                ConverterEvent.Inverser -> recalculer(etat.copy(sens = inverse(etat.sens)))
            }
        }
    }
}

private fun inverse(sens: Sens): Sens {
    return if (sens == Sens.FCFA_VERS_DEVISE) Sens.DEVISE_VERS_FCFA else Sens.FCFA_VERS_DEVISE
}

private fun recalculer(etat: ConverterUiState): ConverterUiState {
    val texte = etat.montant.replace(" ", "").replace(',', '.')
    if (texte.isEmpty()) return etat.copy(resultat = null, montantInvalide = false)

    val montant = texte.toBigDecimalOrNull()
        ?: return etat.copy(resultat = null, montantInvalide = true)
    if (montant.signum() < 0) return etat.copy(resultat = null, montantInvalide = true)

    val converti = convertirDevise(montant, etat.deviseDepart, etat.deviseArrivee)
    return etat.copy(
        resultat = formaterDevise(converti, etat.deviseArrivee),
        montantInvalide = false
    )
}