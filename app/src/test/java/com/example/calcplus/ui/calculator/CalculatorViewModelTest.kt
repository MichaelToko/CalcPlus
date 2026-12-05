package com.example.calcplus.ui.calculator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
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

    @Test
    fun reutiliserEntree_metLeResultatDansLaSaisie() {
        viewModel.onEvent(CalculatorEvent.Chiffre("1"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Chiffre("3"))
        viewModel.onEvent(CalculatorEvent.Egal)

        val id = viewModel.uiState.value.historique.entrees.first().id
        viewModel.onEvent(CalculatorEvent.ReutiliserEntree(id))

        assertEquals("15", viewModel.uiState.value.saisie)
        assertNull(viewModel.uiState.value.resultat)
    }

    @Test
    fun supprimerEntree_retireLEntreeVisee() {
        viewModel.onEvent(CalculatorEvent.Chiffre("1"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Chiffre("3"))
        viewModel.onEvent(CalculatorEvent.Egal)

        viewModel.onEvent(CalculatorEvent.Chiffre("5"))
        viewModel.onEvent(CalculatorEvent.Operateur("×"))
        viewModel.onEvent(CalculatorEvent.Chiffre("4"))
        viewModel.onEvent(CalculatorEvent.Egal)

        val entrees = viewModel.uiState.value.historique.entrees
        assertEquals(2, entrees.size)
        val premierId = entrees.first().id
        val secondId = entrees.last().id

        viewModel.onEvent(CalculatorEvent.SupprimerEntree(premierId))

        val entreesRestantes = viewModel.uiState.value.historique.entrees
        assertEquals(1, entreesRestantes.size)
        assertEquals(secondId, entreesRestantes.first().id)
    }

    @Test
    fun viderHistorique_laisseLHistoriqueVide() {
        viewModel.onEvent(CalculatorEvent.Chiffre("8"))
        viewModel.onEvent(CalculatorEvent.Operateur("+"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))
        viewModel.onEvent(CalculatorEvent.Egal)

        assertEquals(1, viewModel.uiState.value.historique.entrees.size)

        viewModel.onEvent(CalculatorEvent.ViderHistorique)

        assertTrue(viewModel.uiState.value.historique.entrees.isEmpty())
    }

    @Test
    fun reutiliserEntree_avecIdentifiantInexistant_neChangePasLaSaisie() {
        viewModel.onEvent(CalculatorEvent.Chiffre("4"))
        viewModel.onEvent(CalculatorEvent.Chiffre("2"))

        viewModel.onEvent(CalculatorEvent.ReutiliserEntree(99L))

        assertEquals("42", viewModel.uiState.value.saisie)
    }

    private fun CalculatorViewModel.envoyer(vararg evenements: CalculatorEvent) {
        evenements.forEach { onEvent(it) }
    }

    @Test
    fun moinsEnPremier_estAccepte() {
        val vm = CalculatorViewModel()
        vm.envoyer(CalculatorEvent.Operateur("−"), CalculatorEvent.Chiffre("5"))
        assertEquals("−5", vm.uiState.value.saisie)
    }

    @Test
    fun moinsCinqPlusCinq_egal_donneZero() {
        val vm = CalculatorViewModel()
        vm.envoyer(
            CalculatorEvent.Operateur("−"), CalculatorEvent.Chiffre("5"),
            CalculatorEvent.Operateur("+"), CalculatorEvent.Chiffre("5"),
            CalculatorEvent.Egal
        )
        assertEquals("0", vm.uiState.value.resultat)
    }

    @Test
    fun moinsCinqMoinsTrois_egal_donneMoinsHuit() {
        val vm = CalculatorViewModel()
        vm.envoyer(
            CalculatorEvent.Operateur("−"), CalculatorEvent.Chiffre("5"),
            CalculatorEvent.Operateur("−"), CalculatorEvent.Chiffre("3"),
            CalculatorEvent.Egal
        )
        assertEquals("-8", vm.uiState.value.resultat)
    }

    @Test
    fun moinsCinqFoisTrois_egal_donneMoinsQuinze() {
        val vm = CalculatorViewModel()
        vm.envoyer(
            CalculatorEvent.Operateur("−"), CalculatorEvent.Chiffre("5"),
            CalculatorEvent.Operateur("×"), CalculatorEvent.Chiffre("3"),
            CalculatorEvent.Egal
        )
        assertEquals("-15", vm.uiState.value.resultat)
    }

    @Test
    fun plusEnPremier_estIgnore() {
        val vm = CalculatorViewModel()
        vm.envoyer(CalculatorEvent.Operateur("+"), CalculatorEvent.Operateur("×"))
        assertEquals("", vm.uiState.value.saisie)
    }

    @Test
    fun moinsSeul_ignoreLesAutresOperateurs() {
        val vm = CalculatorViewModel()
        vm.envoyer(
            CalculatorEvent.Operateur("−"), CalculatorEvent.Operateur("+"),
            CalculatorEvent.Operateur("×"), CalculatorEvent.Operateur("−")
        )
        assertEquals("−", vm.uiState.value.saisie)
    }

    @Test
    fun moinsSeul_egal_donneSaisieIncomplete() {
        val vm = CalculatorViewModel()
        vm.envoyer(CalculatorEvent.Operateur("−"), CalculatorEvent.Egal)
        assertEquals(ErreurCalcul.SAISIE_INCOMPLETE, vm.uiState.value.erreur)
    }

    @Test
    fun moinsSeul_effacer_viderLaSaisie() {
        val vm = CalculatorViewModel()
        vm.envoyer(CalculatorEvent.Operateur("−"), CalculatorEvent.Effacer)
        assertEquals("", vm.uiState.value.saisie)
    }
}
