package com.example.calcplus.logic

import java.math.BigDecimal
import java.math.RoundingMode

enum class Devise { FCFA, EUR, USD }

// Les taux sont ici, et nulle part ailleurs : changer le taux USD ne demande de modifier qu'une ligne
val FCFA_PAR_EUR = BigDecimal("655.957")
val FCFA_PAR_USD = BigDecimal("600")

fun valeurEnFcfa(d: Devise): BigDecimal {
    return when (d) {
        Devise.FCFA -> BigDecimal.ONE
        Devise.EUR -> FCFA_PAR_EUR
        Devise.USD -> FCFA_PAR_USD
    }
}

fun decimalesAffichees(d: Devise): Int {
    return when (d) {
        Devise.FCFA -> 0
        Devise.EUR, Devise.USD -> 2
    }
}

fun convertirDevise(montant: BigDecimal, de: Devise, vers: Devise): BigDecimal {
    val enFcfa = montant.multiply(valeurEnFcfa(de))
    return enFcfa.divide(valeurEnFcfa(vers), decimalesAffichees(vers), RoundingMode.HALF_UP)
}
fun formaterDevise(valeur: BigDecimal, devise: Devise): String {
    return valeur
        .setScale(decimalesAffichees(devise), RoundingMode.HALF_UP)
        .toPlainString()
        .replace('.', ',')
}