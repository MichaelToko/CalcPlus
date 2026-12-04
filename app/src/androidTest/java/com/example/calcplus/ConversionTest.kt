package com.example.calcplus

import com.example.calcplus.logic.Devise
import com.example.calcplus.logic.convertirDevise
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal


class ConversionTest {

    private fun egal(attendu: String, obtenu: BigDecimal) {
        assertEquals(0, obtenu.compareTo(BigDecimal(attendu)))
    }

    @Test
    fun fcfaVersEur_centMille_donne152Virgule45() {
        egal("152.45", convertirDevise(BigDecimal("100000"), Devise.FCFA, Devise.EUR))
    }

    @Test
    fun fcfaVersUsd_centMille_donne166Virgule67() {
        egal("166.67", convertirDevise(BigDecimal("100000"), Devise.FCFA, Devise.USD))
    }

    @Test
    fun eurVersFcfa_unEuro_donne656() {
        egal("656", convertirDevise(BigDecimal("1"), Devise.EUR, Devise.FCFA))
    }

    @Test
    fun usdVersEur_centDollars_passeParLeFcfa() {
        egal("91.47", convertirDevise(BigDecimal("100"), Devise.USD, Devise.EUR))
    }

    @Test
    fun memeDevise_cinquanteEuros_resteCinquante() {
        egal("50", convertirDevise(BigDecimal("50"), Devise.EUR, Devise.EUR))
    }

    @Test
    fun allerRetour_perdAuMaximumUnFcfaAcauseDeLArrondi() {
        val enEur = convertirDevise(BigDecimal("100000"), Devise.FCFA, Devise.EUR)
        val retour = convertirDevise(enEur, Devise.EUR, Devise.FCFA)
        val ecart = retour.subtract(BigDecimal("100000")).abs()
        assertTrue(ecart <= BigDecimal.ONE)
    }
}