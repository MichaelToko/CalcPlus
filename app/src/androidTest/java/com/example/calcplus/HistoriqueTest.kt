package com.example.calcplus

import com.example.calcplus.logic.Historique
import com.example.calcplus.logic.formater
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.math.BigDecimal

class HistoriqueTest {

    @Test
    fun formater_zerosInutilesEnFin_sontSupprimes() {
        assertEquals("62,5", formater(BigDecimal("62.5000000000")))
    }

    @Test
    fun formater_entierAvecZerosFinaux_resteUnEntier() {
        assertEquals("100", formater(BigDecimal("100")))
    }

    @Test
    fun formater_negatifSansDecimales_garderLeSigne() {
        assertEquals("-2", formater(BigDecimal("-2.0")))
    }

    @Test
    fun ajouter_deuxCalculs_gardeLOrdreEtDesIdentifiantsDifferents() {
        val h = Historique().ajouter("12+3", BigDecimal("15")).ajouter("2×4", BigDecimal("8"))
        assertEquals(listOf("12+3", "2×4"), h.entrees.map { it.expression })
        assertEquals(listOf(1L, 2L), h.entrees.map { it.id })
    }

    @Test
    fun ajouter_neModifiePasLAncienHistorique() {
        val avant = Historique()
        avant.ajouter("1+1", BigDecimal("2"))
        assertEquals(0, avant.entrees.size)
    }

    @Test
    fun trouver_identifiantInexistant_renvoieNull() {
        assertNull(Historique().trouver(42))
    }
    @Test
    fun supprimer_premiereEntree_neLaisseQueLaSeconde() {
        val h = Historique()
            .ajouter("12+3", BigDecimal("15"))
            .ajouter("2×4", BigDecimal("8"))
            .supprimer(1)
        assertEquals(listOf("2×4"), h.entrees.map { it.expression })
    }
    @Test
    fun effacerTout_viderPuisAjouter_neReutilisePasLesIdentifiants() {
        val h = Historique()
            .ajouter("1+1", BigDecimal("2"))
            .ajouter("2+2", BigDecimal("4"))
            .effacerTout()
            .ajouter("3+3", BigDecimal("6"))
        assertEquals(3L, h.entrees.first().id)
    }
    @Test
    fun trouver_identifiantExistant_renvoieLaBonneEntree() {
        val h = Historique()
            .ajouter("12+3", BigDecimal("15"))
            .ajouter("2×4", BigDecimal("8"))
        val entree = h.trouver(2)
        assertEquals("2×4", entree?.expression)
    }
}