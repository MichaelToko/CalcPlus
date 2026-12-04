package com.example.calcplus.ui.calculator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import java.math.BigDecimal

class CalculatorViewModelTest {

    private lateinit var viewModel: CalculatorViewModel

    @Before
    fun setUp() {
        viewModel = CalculatorViewModel()
    }

    @Test
    fun stateInitial_estCorrect() {
        val state = viewModel.uiState.value
        assertEquals("", state.saisie)
        assertNull(state.resultat)
        assertNull(state.erreur)
        assertEquals(0, state.historique.entrees.size)
        assertEquals("", state.ligneHaute)
        assertEquals("0", state.ligneBasse)
    }

    @Test
    fun onEvent_chiffres_construitLaSaisie() {
        viewModel.onEvent(CalculatorEvent.Chiffre("1"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))
        viewModel.onEvent(CalculatorEvent.Chiffre("3"))

        val state = viewModel.uiState.value
        assertEquals("123", state.saisie)
        assertNull(state.resultat)
        assertNull(state.erreur)
        assertEquals("", state.ligneHaute)
        assertEquals("123", state.ligneBasse)
    }

    @Test
    fun onEvent_chiffreApresResultat_recommenceNouvelleSaisie() {
        viewModel.onEvent(CalculatorEvent.Chiffre("5"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Chiffre("3"))
        viewModel.onEvent(CalculatorEvent.Egal)

        assertEquals("8", viewModel.uiState.value.resultat)

        viewModel.onEvent(CalculatorEvent.Chiffre("9"))

        val state = viewModel.uiState.value
        assertEquals("9", state.saisie)
        assertNull(state.resultat)
        assertNull(state.erreur)
    }

    @Test
    fun onEvent_operateurSurSaisieVide_neFaitRien() {
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        assertEquals("", viewModel.uiState.value.saisie)
    }

    @Test
    fun onEvent_operateur_ajouteEtRemplaceDernierOperateur() {
        viewModel.onEvent(CalculatorEvent.Chiffre("5"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        assertEquals("5+", viewModel.uiState.value.saisie)

        viewModel.onEvent(CalculatorEvent.Operateur("×"))
        assertEquals("5×", viewModel.uiState.value.saisie)
    }

    @Test
    fun onEvent_operateurApresResultat_utiliseLeResultatCommeBase() {
        viewModel.onEvent(CalculatorEvent.Chiffre("1"))
        viewModel.onEvent(CalculatorEvent.Chiffre("0"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Chiffre("5"))
        viewModel.onEvent(CalculatorEvent.Egal)

        assertEquals("15", viewModel.uiState.value.resultat)

        viewModel.onEvent(CalculatorEvent.Operateur("−"))

        val state = viewModel.uiState.value
        assertEquals("15−", state.saisie)
        assertNull(state.resultat)
    }

    @Test
    fun onEvent_virgule_ajouteZeroVirguleSurSaisieVide() {
        viewModel.onEvent(CalculatorEvent.Virgule)

        val state = viewModel.uiState.value
        assertEquals("0,", state.saisie)
        assertNull(state.resultat)
    }

    @Test
    fun onEvent_virgule_ajouteVirguleApresNombre() {
        viewModel.onEvent(CalculatorEvent.Chiffre("7"))
        viewModel.onEvent(CalculatorEvent.Virgule)

        assertEquals("7,", viewModel.uiState.value.saisie)
    }

    @Test
    fun onEvent_virgule_ignoreSiDejaPresenteDansLeNombreCourant() {
        viewModel.onEvent(CalculatorEvent.Chiffre("3"))
        viewModel.onEvent(CalculatorEvent.Virgule)
        viewModel.onEvent(CalculatorEvent.Chiffre("1"))
        viewModel.onEvent(CalculatorEvent.Virgule)

        assertEquals("3,1", viewModel.uiState.value.saisie)
    }

    @Test
    fun onEvent_virguleApresOperateur_ajouteZeroVirgule() {
        viewModel.onEvent(CalculatorEvent.Chiffre("4"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Virgule)

        assertEquals("4+0,", viewModel.uiState.value.saisie)
    }

    @Test
    fun onEvent_virguleApresResultat_recommenceSaisieAvecZeroVirgule() {
        viewModel.onEvent(CalculatorEvent.Chiffre("6"))
        viewModel.onEvent(CalculatorEvent.Operateur("×"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))
        viewModel.onEvent(CalculatorEvent.Egal)

        viewModel.onEvent(CalculatorEvent.Virgule)

        val state = viewModel.uiState.value
        assertEquals("0,", state.saisie)
        assertNull(state.resultat)
    }

    @Test
    fun onEvent_effacer_supprimeDernierCaractere() {
        viewModel.onEvent(CalculatorEvent.Chiffre("1"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))
        viewModel.onEvent(CalculatorEvent.Effacer)

        assertEquals("1", viewModel.uiState.value.saisie)
    }

    @Test
    fun onEvent_effacerSurSaisieVide_neFaitRien() {
        viewModel.onEvent(CalculatorEvent.Effacer)
        assertEquals("", viewModel.uiState.value.saisie)
    }

    @Test
    fun onEvent_toutEffacer_reinitialiseSaisieEtResultatMaisConserveHistorique() {
        viewModel.onEvent(CalculatorEvent.Chiffre("8"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))
        viewModel.onEvent(CalculatorEvent.Egal)

        assertEquals(1, viewModel.uiState.value.historique.entrees.size)

        viewModel.onEvent(CalculatorEvent.Chiffre("5"))
        viewModel.onEvent(CalculatorEvent.ToutEffacer)

        val state = viewModel.uiState.value
        assertEquals("", state.saisie)
        assertNull(state.resultat)
        assertNull(state.erreur)
        assertEquals(1, state.historique.entrees.size)
    }

    @Test
    fun onEvent_egal_calculeResultatEtMetAJourHistorique() {
        viewModel.onEvent(CalculatorEvent.Chiffre("1"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Chiffre("3"))
        viewModel.onEvent(CalculatorEvent.Egal)

        val state = viewModel.uiState.value
        assertEquals("15", state.resultat)
        assertNull(state.erreur)
        assertEquals("12+3", state.ligneHaute)
        assertEquals("15", state.ligneBasse)
        assertEquals(1, state.historique.entrees.size)
        val entree = state.historique.entrees.first()
        assertEquals("12+3", entree.expression)
        assertEquals(BigDecimal("15"), entree.resultat)
    }

    @Test
    fun onEvent_egalRepete_neModifiePasLEtat() {
        viewModel.onEvent(CalculatorEvent.Chiffre("4"))
        viewModel.onEvent(CalculatorEvent.Operateur("×"))
        viewModel.onEvent(CalculatorEvent.Chiffre("5"))
        viewModel.onEvent(CalculatorEvent.Egal)

        val stateApresPremierEgal = viewModel.uiState.value
        viewModel.onEvent(CalculatorEvent.Egal)
        val stateApresSecondEgal = viewModel.uiState.value

        assertEquals(stateApresPremierEgal, stateApresSecondEgal)
    }

    @Test
    fun onEvent_egal_gereErreurSaisieVide() {
        viewModel.onEvent(CalculatorEvent.Egal)

        val state = viewModel.uiState.value
        assertEquals(ErreurCalcul.SAISIE_VIDE, state.erreur)
        assertNull(state.resultat)
    }

    @Test
    fun onEvent_egal_gereErreurDivisionParZero() {
        viewModel.onEvent(CalculatorEvent.Chiffre("1"))
        viewModel.onEvent(CalculatorEvent.Chiffre("0"))
        viewModel.onEvent(CalculatorEvent.Operateur("÷"))
        viewModel.onEvent(CalculatorEvent.Chiffre("0"))
        viewModel.onEvent(CalculatorEvent.Egal)

        val state = viewModel.uiState.value
        assertEquals(ErreurCalcul.DIVISION_PAR_ZERO, state.erreur)
        assertNull(state.resultat)
    }

    @Test
    fun onEvent_egal_gereErreurSaisieIncomplete() {
        viewModel.onEvent(CalculatorEvent.Chiffre("5"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Egal)

        val state = viewModel.uiState.value
        assertEquals(ErreurCalcul.SAISIE_INCOMPLETE, state.erreur)
        assertNull(state.resultat)
    }
}
