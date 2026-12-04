package com.example.calcplus.logic

import java.math.BigDecimal
import java.math.RoundingMode

enum class Operation { ADDITION, SOUSTRACTION, MULTIPLICATION, DIVISION }

/*sealed interface ResultatCalcul {
    data class Succes(val valeur: BigDecimal) : ResultatCalcul
    data object DivisionParZero : ResultatCalcul
}*/
sealed interface ResultatCalcul {
    data class Succes(val valeur: BigDecimal) : ResultatCalcul
    data object DivisionParZero : ResultatCalcul
    data object SaisieVide : ResultatCalcul
    data object SaisieIncomplete : ResultatCalcul
    data object OperateurDouble : ResultatCalcul
    data object NombreInvalide : ResultatCalcul
}

fun calculer(a: BigDecimal, op: Operation, b: BigDecimal): ResultatCalcul {
    return when (op) {
        Operation.ADDITION -> ResultatCalcul.Succes(a + b)
        Operation.SOUSTRACTION -> ResultatCalcul.Succes(a - b)
        Operation.MULTIPLICATION -> ResultatCalcul.Succes(a * b)
        Operation.DIVISION -> {
            if (b.compareTo(BigDecimal.ZERO) == 0) {
                ResultatCalcul.DivisionParZero
            } else {
                ResultatCalcul.Succes(a.divide(b, 10, RoundingMode.HALF_UP))
            }
        }
    }
}
fun operationDepuisSymbole(c: Char): Operation? {
    return when (c) {
        '+' -> Operation.ADDITION
        '-' -> Operation.SOUSTRACTION
        '×' -> Operation.MULTIPLICATION
        '÷' -> Operation.DIVISION
        else -> null
    }
}

/*fun evaluer(expression: String): ResultatCalcul {
    val texte = expression.replace(" ", "").replace(",", ".")
    if (texte.isEmpty()) return ResultatCalcul.SaisieVide

    val position = texte.indexOfFirst { operationDepuisSymbole(it) != null }
    if (position == -1) {
        val nombre = texte.toBigDecimalOrNull() ?: return ResultatCalcul.NombreInvalide
        return ResultatCalcul.Succes(nombre)
    }
    if (position == 0) return ResultatCalcul.SaisieIncomplete

    val operation = operationDepuisSymbole(texte[position]) ?: return ResultatCalcul.NombreInvalide
    val gauche = texte.substring(0, position)
    val droite = texte.substring(position + 1)
    if (droite.isEmpty()) return ResultatCalcul.SaisieIncomplete
    if (operationDepuisSymbole(droite[0]) != null) return ResultatCalcul.OperateurDouble

    val a = gauche.toBigDecimalOrNull() ?: return ResultatCalcul.NombreInvalide
    val b = droite.toBigDecimalOrNull() ?: return ResultatCalcul.NombreInvalide
    return calculer(a, operation, b)
}*/
fun evaluer(expression: String): ResultatCalcul {
    val brut = expression.replace(" ", "").replace(",", ".").replace("−", "-")
    if (brut.isEmpty()) return ResultatCalcul.SaisieVide
    // astuce : « -5+3 » devient « 0-5+3 », ce qui donne le même résultat
    val texte = if (brut.startsWith("-")) "0$brut" else brut

    // 1. Découpage en nombres et opérations
    val nombres = mutableListOf<BigDecimal>()
    val operations = mutableListOf<Operation>()
    var courant = ""
    for (c in texte) {
        val op = operationDepuisSymbole(c)
        if (op == null) {
            courant += c
        } else {
            if (courant.isEmpty()) {
                return if (nombres.isEmpty()) ResultatCalcul.SaisieIncomplete
                else ResultatCalcul.OperateurDouble
            }
            val nombre = courant.toBigDecimalOrNull() ?: return ResultatCalcul.NombreInvalide
            nombres.add(nombre)
            operations.add(op)
            courant = ""
        }
    }
    if (courant.isEmpty()) return ResultatCalcul.SaisieIncomplete
    nombres.add(courant.toBigDecimalOrNull() ?: return ResultatCalcul.NombreInvalide)

    // 2. Passe 1 : × et ÷ sont fusionnés avec le nombre précédent
    val termes = mutableListOf(nombres[0])
    val signes = mutableListOf<Operation>()
    for (i in operations.indices) {
        val op = operations[i]
        val suivant = nombres[i + 1]
        if (op == Operation.MULTIPLICATION || op == Operation.DIVISION) {
            when (val r = calculer(termes.last(), op, suivant)) {
                is ResultatCalcul.Succes -> termes[termes.lastIndex] = r.valeur
                else -> return r
            }
        } else {
            signes.add(op)
            termes.add(suivant)
        }
    }

    // 3. Passe 2 : + et - de gauche à droite
    var total = termes[0]
    for (i in signes.indices) {
        when (val r = calculer(total, signes[i], termes[i + 1])) {
            is ResultatCalcul.Succes -> total = r.valeur
            else -> return r
        }
    }
    return ResultatCalcul.Succes(total)
}