package com.example.calcplus

import com.example.calcplus.logic.Devise
import com.example.calcplus.ui.converter.ConverterEvent
import com.example.calcplus.ui.converter.ConverterViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ConverterViewModelTest {

    @Test
    fun centMilleFcfa_donnent152Virgule45Euros() {
        val vm = ConverterViewModel()
        vm.onEvent(ConverterEvent.MontantModifie("100000"))
        assertEquals("152,45", vm.uiState.value.resultat)
    }

    @Test
    fun centMilleFcfa_avecDeviseDollar_donne166Virgule67() {
        val vm = ConverterViewModel()
        vm.onEvent(ConverterEvent.MontantModifie("100000"))
        vm.onEvent(ConverterEvent.DeviseChoisie(Devise.USD))
        assertEquals("166,67", vm.uiState.value.resultat)
    }

    @Test
    fun apresInverser_unEuro_donne656Fcfa() {
        val vm = ConverterViewModel()
        vm.onEvent(ConverterEvent.Inverser)
        vm.onEvent(ConverterEvent.MontantModifie("1"))
        assertEquals("656", vm.uiState.value.resultat)
    }

    @Test
    fun montantVide_resultatNullEtMontantInvalideFalse() {
        val vm = ConverterViewModel()
        vm.onEvent(ConverterEvent.MontantModifie(""))
        assertNull(vm.uiState.value.resultat)
        assertFalse(vm.uiState.value.montantInvalide)
    }

    @Test
    fun montantAbc_resultatNullEtMontantInvalideTrue() {
        val vm = ConverterViewModel()
        vm.onEvent(ConverterEvent.MontantModifie("abc"))
        assertNull(vm.uiState.value.resultat)
        assertTrue(vm.uiState.value.montantInvalide)
    }

    @Test
    fun montantAvecEspace_donneMemeResultatQueSansEspace() {
        val vm = ConverterViewModel()
        vm.onEvent(ConverterEvent.MontantModifie("100 000"))
        assertEquals("152,45", vm.uiState.value.resultat)
    }
}
