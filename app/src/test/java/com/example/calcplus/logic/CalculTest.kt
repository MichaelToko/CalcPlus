package com.example.calcplus.logic

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal

class CalculTest {

    private fun assertSuccesEquals(expected: String, actualResult: ResultatCalcul) {
        assertTrue("Attendu ResultatCalcul.Succes mais obtenu $actualResult", actualResult is ResultatCalcul.Succes)
        val actualValue = (actualResult as ResultatCalcul.Succes).valeur
        val expectedValue = BigDecimal(expected)
        assertTrue(
            "Valeur attendue $expectedValue mais obtenu $actualValue",
            expectedValue.compareTo(actualValue) == 0
        )
    }

    // --- Tests pour calculer() ---

    @Test
    fun calculer_addition_retourneSommeExacte() {
        val result = calculer(BigDecimal("5"), Operation.ADDITION, BigDecimal("3"))
        assertSuccesEquals("8", result)
    }

    @Test
    fun calculer_soustraction_retourneDifferenceExacte() {
        val result = calculer(BigDecimal("10"), Operation.SOUSTRACTION, BigDecimal("4"))
        assertSuccesEquals("6", result)
    }

    @Test
    fun calculer_multiplication_retourneProduitExact() {
        val result = calculer(BigDecimal("6"), Operation.MULTIPLICATION, BigDecimal("7"))
        assertSuccesEquals("42", result)
    }

    @Test
    fun calculer_division_retourneQuotientExact() {
        val result = calculer(BigDecimal("10"), Operation.DIVISION, BigDecimal("2"))
        assertSuccesEquals("5", result)
    }

    @Test
    fun calculer_division_avecArrondi() {
        val result = calculer(BigDecimal("1"), Operation.DIVISION, BigDecimal("3"))
        assertSuccesEquals("0.3333333333", result)
    }

    @Test
    fun calculer_divisionParZero_retourneDivisionParZero() {
        val result = calculer(BigDecimal("5"), Operation.DIVISION, BigDecimal.ZERO)
        assertEquals(ResultatCalcul.DivisionParZero, result)
    }

    // --- Tests pour operationDepuisSymbole() ---

    @Test
    fun operationDepuisSymbole_symbolesValides_retourneOperationCorrecte() {
        assertEquals(Operation.ADDITION, operationDepuisSymbole('+'))
        assertEquals(Operation.SOUSTRACTION, operationDepuisSymbole('-'))
        assertEquals(Operation.MULTIPLICATION, operationDepuisSymbole('×'))
        assertEquals(Operation.DIVISION, operationDepuisSymbole('÷'))
    }

    @Test
    fun operationDepuisSymbole_symbolesInvalides_retourneNull() {
        assertEquals(null, operationDepuisSymbole('*'))
        assertEquals(null, operationDepuisSymbole('/'))
        assertEquals(null, operationDepuisSymbole('a'))
        assertEquals(null, operationDepuisSymbole('1'))
    }

    // --- Tests pour evaluer() ---

    @Test
    fun evaluer_saisieVideOuEspaces_retourneSaisieVide() {
        assertEquals(ResultatCalcul.SaisieVide, evaluer(""))
        assertEquals(ResultatCalcul.SaisieVide, evaluer("   "))
    }

    @Test
    fun evaluer_nombreSeul_retourneNombre() {
        assertSuccesEquals("42", evaluer("42"))
        assertSuccesEquals("3.14", evaluer("3.14"))
        assertSuccesEquals("3.14", evaluer("3,14"))
    }

    @Test
    fun evaluer_nombreNegatif() {
        assertSuccesEquals("-5", evaluer("-5"))
        assertSuccesEquals("-2", evaluer("-5 + 3"))
        assertSuccesEquals("-2", evaluer("−5 + 3")) // avec le signe moins typographique
    }

    @Test
    fun evaluer_operationsSimples() {
        assertSuccesEquals("5", evaluer("2 + 3"))
        assertSuccesEquals("6", evaluer("10 - 4"))
        assertSuccesEquals("12", evaluer("3 × 4"))
        assertSuccesEquals("5", evaluer("20 ÷ 4"))
    }

    @Test
    fun evaluer_prioriteDesOperateurs() {
        // Multiplication avant Addition
        assertSuccesEquals("14", evaluer("2 + 3 × 4"))
        // Division avant Soustraction
        assertSuccesEquals("7", evaluer("10 - 6 ÷ 2"))
        // Combinaisons multiples
        assertSuccesEquals("26", evaluer("2 × 3 + 4 × 5"))
    }

    @Test
    fun evaluer_evalutationDeGaucheAGauche_memePriorite() {
        assertSuccesEquals("5", evaluer("10 - 2 - 3"))
        assertSuccesEquals("3", evaluer("24 ÷ 4 ÷ 2"))
    }

    @Test
    fun evaluer_divisionParZero() {
        assertEquals(ResultatCalcul.DivisionParZero, evaluer("10 ÷ 0"))
        assertEquals(ResultatCalcul.DivisionParZero, evaluer("5 + 10 ÷ 0"))
        assertEquals(ResultatCalcul.DivisionParZero, evaluer("10 ÷ 0 × 5"))
    }

    @Test
    fun evaluer_expressionsIncompletes() {
        assertEquals(ResultatCalcul.SaisieIncomplete, evaluer("5 +"))
        assertEquals(ResultatCalcul.SaisieIncomplete, evaluer("+5"))
        assertEquals(ResultatCalcul.SaisieIncomplete, evaluer("× 5"))
        assertEquals(ResultatCalcul.SaisieIncomplete, evaluer("-"))
    }

    @Test
    fun evaluer_operateursDoubles() {
        assertEquals(ResultatCalcul.OperateurDouble, evaluer("5 ++ 3"))
        assertEquals(ResultatCalcul.OperateurDouble, evaluer("5 + × 3"))
        assertEquals(ResultatCalcul.OperateurDouble, evaluer("5 - - 3"))
    }

    private fun valeurDe(resultat: ResultatCalcul): BigDecimal {
        assertTrue(resultat is ResultatCalcul.Succes)
        return (resultat as ResultatCalcul.Succes).valeur
    }

    @Test
    fun evaluer_moinsTypographiqueInitial_moinsCinqPlusCinq_donneZero() {
        assertEquals(0, valeurDe(evaluer("−5+5")).compareTo(BigDecimal("0")))
    }

    @Test
    fun evaluer_nombresInvalides() {
        assertEquals(ResultatCalcul.NombreInvalide, evaluer("5.2.3 + 4"))
        assertEquals(ResultatCalcul.NombreInvalide, evaluer("abc"))
        assertEquals(ResultatCalcul.NombreInvalide, evaluer("5 + xyz"))
    }
}
