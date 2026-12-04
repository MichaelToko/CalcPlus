package com.example.calcplus.logic


import java.math.BigDecimal

// 62.5000000000 devient « 62,5 » ; 100 reste « 100 » ; -2.0 devient « -2 »
fun formater(valeur: BigDecimal): String {
    val sansZeros = valeur.stripTrailingZeros()
    val propre = if (sansZeros.scale() < 0) sansZeros.setScale(0) else sansZeros
    return propre.toPlainString().replace('.', ',')
}

data class EntreeHistorique(val id: Long, val expression: String, val resultat: BigDecimal)

data class Historique(
    val entrees: List<EntreeHistorique> = emptyList(),
    val prochainId: Long = 1
) {
    fun ajouter(expression: String, resultat: BigDecimal): Historique {
        val entree = EntreeHistorique(prochainId, expression, resultat)
        return copy(entrees = entrees + entree, prochainId = prochainId + 1)
    }

    fun supprimer(id: Long): Historique {
        return copy(entrees = entrees.filter { it.id != id })
    }

    fun effacerTout(): Historique {
        return copy(entrees = emptyList())
    }

    fun trouver(id: Long): EntreeHistorique? {
        return entrees.find { it.id == id }
    }
}