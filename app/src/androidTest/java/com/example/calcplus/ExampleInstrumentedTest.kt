package com.example.calcplus.logic

import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.BigDecimal

class CalculTest {

    private fun valeurDe(resultat: ResultatCalcul): BigDecimal {
        return when (resultat) {
            is ResultatCalcul.Succes -> resultat.valeur
            else -> throw AssertionError("Succes attendu, obtenu : $resultat")
        }
    }

    @Test
    fun calculer_addition_decimalesExactes() {
        val resultat = calculer(BigDecimal("0.1"), Operation.ADDITION, BigDecimal("0.2"))
        assertEquals(0, valeurDe(resultat).compareTo(BigDecimal("0.3")))
    }

    @Test
    fun calculer_division_dixSurQuatre_donneDeuxVirguleCinq() {
        val resultat = calculer(BigDecimal("10"), Operation.DIVISION, BigDecimal("4"))
        assertEquals(0, valeurDe(resultat).compareTo(BigDecimal("2.5")))
    }
    @Test
    fun calculer_soustraction_cinqMoinsHuit_donneMoinsTrois() {
        val resultat = calculer(BigDecimal("5"), Operation.SOUSTRACTION, BigDecimal("8"))
        assertEquals(0, valeurDe(resultat).compareTo(BigDecimal("-3")))
    }
    @Test
    fun calculer_multiplication_zer0cinqFoisquatre_donneDeux() {
        val resultat = calculer(BigDecimal("0.5"), Operation.MULTIPLICATION, BigDecimal("4"))
        assertEquals(0, valeurDe(resultat).compareTo(BigDecimal("2")))
    }
    @Test
    fun calculer_division_unSurTrois_neSeTermineJamaisMaisNePlantePas() {
        val resultat = calculer(BigDecimal("1"), Operation.DIVISION, BigDecimal("3"))
        assertEquals(0, valeurDe(resultat).compareTo(BigDecimal("0.3333333333")))
    }

    @Test
    fun calculer_division_parZero_renvoieDivisionParZero() {
        val resultat = calculer(BigDecimal("5"), Operation.DIVISION, BigDecimal("0"))
        assertEquals(ResultatCalcul.DivisionParZero, resultat)
    }
    @Test
    fun evaluer_additionSimple_douzePlusTrois_donneQuinze() {
        assertEquals(0, valeurDe(evaluer("12+3")).compareTo(BigDecimal("15")))
    }

    @Test
    fun evaluer_espacesAutourDeLOperateur_sontIgnores() {
        assertEquals(0, valeurDe(evaluer("12 + 3")).compareTo(BigDecimal("15")))
    }

    @Test
    fun evaluer_virguleDecimale_septVirguleCinqFoisDeux_donneQuinze() {
        assertEquals(0, valeurDe(evaluer("7,5×2")).compareTo(BigDecimal("15")))
    }

    @Test
    fun evaluer_nombreSeul_renvoieCeNombre() {
        assertEquals(0, valeurDe(evaluer("12")).compareTo(BigDecimal("12")))
    }

    @Test
    fun evaluer_divisionParZero_renvoieDivisionParZero() {
        assertEquals(ResultatCalcul.DivisionParZero, evaluer("12÷0"))
    }

    @Test
    fun evaluer_texteVide_renvoieSaisieVide() {
        assertEquals(ResultatCalcul.SaisieVide, evaluer(""))
    }

    @Test
    fun evaluer_operateurSansSecondNombre_renvoieSaisieIncomplete() {
        assertEquals(ResultatCalcul.SaisieIncomplete, evaluer("12+"))
    }

    @Test
    fun evaluer_deuxOperateursDeSuite_renvoieOperateurDouble() {
        assertEquals(ResultatCalcul.OperateurDouble, evaluer("12++3"))
    }

    @Test
    fun evaluer_nombreAvecDeuxPoints_renvoieNombreInvalide() {
        assertEquals(ResultatCalcul.NombreInvalide, evaluer("1.2.3+4"))
    }
    @Test
    fun evaluer_priorite_multiplicationAvantAddition_donneVingtQuatre() {
        assertEquals(0, valeurDe(evaluer("12+3×4")).compareTo(BigDecimal("24")))
    }

    @Test
    fun evaluer_priorite_multiplicationEnPremier_douzeFoisTroisPlusQuatre() {
        assertEquals(0, valeurDe(evaluer("12×3+4")).compareTo(BigDecimal("40")))
    }

    @Test
    fun evaluer_soustractionsEnchainees_vontDeGaucheADroite() {
        assertEquals(0, valeurDe(evaluer("10-4-3")).compareTo(BigDecimal("3")))
    }

    @Test
    fun evaluer_divisionsEnchainees_vontDeGaucheADroite() {
        assertEquals(0, valeurDe(evaluer("100÷10÷2")).compareTo(BigDecimal("5")))
    }

    @Test
    fun evaluer_expressionMixte_donneOnze() {
        assertEquals(0, valeurDe(evaluer("2+3×4-6÷2")).compareTo(BigDecimal("11")))
    }

    @Test
    fun evaluer_exempleDuDeck_cent25Fois4Divise8_donne62Virgule5() {
        assertEquals(0, valeurDe(evaluer("125×4÷8")).compareTo(BigDecimal("62.5")))
    }

    @Test
    fun evaluer_moinsInitial_moinsCinqPlusTrois_donneMoinsDeux() {
        assertEquals(0, valeurDe(evaluer("-5+3")).compareTo(BigDecimal("-2")))
    }

    @Test
    fun evaluer_moinsInitial_moinsDeuxFoisTrois_donneMoinsSix() {
        assertEquals(0, valeurDe(evaluer("-2×3")).compareTo(BigDecimal("-6")))
    }

    @Test
    fun evaluer_divisionParZeroDansUneChaine_renvoieDivisionParZero() {
        assertEquals(ResultatCalcul.DivisionParZero, evaluer("12+3÷0"))
    }

    @Test
    fun evaluer_operateurSansPremierNombre_renvoieSaisieIncomplete() {
        assertEquals(ResultatCalcul.SaisieIncomplete, evaluer("+5"))
    }

    @Test
    fun evaluer_operateurApresOperateur_renvoieOperateurDouble() {
        assertEquals(ResultatCalcul.OperateurDouble, evaluer("12×-3"))
    }
}